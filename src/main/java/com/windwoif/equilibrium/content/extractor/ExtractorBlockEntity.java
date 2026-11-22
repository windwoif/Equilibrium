package com.windwoif.equilibrium.content.extractor;

import com.simibubi.create.content.kinetics.simpleRelays.SimpleKineticBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.CenteredSideValueBoxTransform;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.INamedIconOptions;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollOptionBehaviour;
import com.simibubi.create.foundation.gui.AllIcons;
import com.windwoif.equilibrium.content.chemicalStack.ChemicalStackItem;
import com.windwoif.equilibrium.content.reactors.reactorCore.Reactor;
import com.windwoif.equilibrium.content.reactors.reactorEntity.ReactorEntity;
import com.windwoif.equilibrium.content.recipe.chemical.Chemical;
import com.windwoif.equilibrium.content.recipe.material.ItemMaterial;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ExtractorBlockEntity extends SimpleKineticBlockEntity {
    /** Progress needed for one operation, to be reached at 32 RPM in one second. */
    private static final int PROGRESS_PER_OPERATION = 640;
    /** One portion is at most one cubic metre. */
    private static final double MAX_PORTION_VOLUME = 1000;

    public enum OutputMode implements INamedIconOptions {
        MATERIAL(AllIcons.I_3x3, "Material"),
        CHEMICAL_STACK(AllIcons.I_ADD, "Chemical Stack");

        private final AllIcons icon;
        private final String translationKey;

        OutputMode(AllIcons icon, String translationKey) {
            this.icon = icon;
            this.translationKey = translationKey;
        }

        @Override
        public AllIcons getIcon() {
            return icon;
        }

        @Override
        public String getTranslationKey() {
            return translationKey;
        }
    }

    private ScrollOptionBehaviour<OutputMode> mode;
    private int progress;

    public ExtractorBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
        super.addBehaviours(behaviours);
        mode = new ScrollOptionBehaviour<>(OutputMode.class, Component.literal("Output"), this, new ModeValueBox());
        behaviours.add(mode);
    }

    @Override
    public void tick() {
        super.tick();
        if (level == null || level.isClientSide || isOverStressed()) return;
        float speed = Math.abs(getSpeed());
        if (speed == 0) return;

        progress += (int) speed;
        if (progress < PROGRESS_PER_OPERATION) return;
        progress = 0;
        output();
    }

    private void output() {
        ReactorEntity reactor = findReactor();
        if (reactor == null) return;
        Reactor core = reactor.getReactor();
        if (core == null) return;

        IItemHandler handler = handlerBelow();
        boolean openBelow = isOpenBelow();
        if (handler == null && !openBelow) return;

        ItemStack result = switch (mode.get()) {
            case MATERIAL -> extractMaterial(core);
            case CHEMICAL_STACK -> extractChemicalStack(core);
        };
        if (result == null || result.isEmpty()) return;

        if (handler != null) {
            result = ItemHandlerHelper.insertItem(handler, result, false);
            if (result.isEmpty()) return;
        }
        if (openBelow) {
            dropBelow(result);
        } else {
            restore(core, result);
        }
    }

    private IItemHandler handlerBelow() {
        if (level == null) return null;
        BlockEntity target = level.getBlockEntity(worldPosition.below());
        return target == null ? null : target.getCapability(ForgeCapabilities.ITEM_HANDLER, Direction.UP).orElse(null);
    }

    private boolean isOpenBelow() {
        if (level == null) return false;
        BlockPos below = worldPosition.below();
        return level.getBlockState(below).getCollisionShape(level, below).isEmpty();
    }

    private void dropBelow(ItemStack stack) {
        if (!(level instanceof ServerLevel serverLevel)) return;
        ItemEntity drop = new ItemEntity(serverLevel,
                worldPosition.getX() + 0.5, worldPosition.getY() - 0.25, worldPosition.getZ() + 0.5, stack);
        drop.setDeltaMovement(0, -0.1, 0);
        drop.setDefaultPickUpDelay();
        serverLevel.addFreshEntity(drop);
    }

    private void restore(Reactor core, ItemStack stack) {
        Map<Chemical, Long> contents = stack.getItem() instanceof ChemicalStackItem chemicalStack
                ? chemicalStack.getContents(stack)
                : ItemMaterial.resolveItem(stack.getItem()).orElse(Map.of());
        contents.forEach((chemical, amount) -> core.changeChemical(chemical, amount, core.getTemperature()));
    }

    private ItemStack extractMaterial(Reactor core) {
        Optional<ItemMaterial> material = ItemMaterial.get(core.getPhase(Chemical.State.SOLID));
        if (material.isEmpty()) return null;

        Item item = material.get().getItem();
        Map<Chemical, Long> portion = ItemMaterial.resolveItem(item).orElse(null);
        if (portion == null) return null;
        return core.extractMaterial(Chemical.State.SOLID, portion) ? new ItemStack(item) : null;
    }

    private ItemStack extractChemicalStack(Reactor core) {
        double volume = Math.min(MAX_PORTION_VOLUME, core.getContentVolume(Chemical.State.SOLID));
        if (volume <= 0) return null;

        Map<Chemical, Long> removed = core.remove(Chemical.State.SOLID, volume);
        return removed.isEmpty() ? null : ChemicalStackItem.create(removed);
    }

    private ReactorEntity findReactor() {
        if (level == null) return null;
        AABB box = new AABB(worldPosition.above());
        return level.getEntitiesOfClass(ReactorEntity.class, box).stream().findFirst().orElse(null);
    }

    @Override
    public float calculateStressApplied() {
        lastStressApplied = 4;
        return 4;
    }

    @Override
    protected boolean isNoisy() {
        return true;
    }

    public static class ModeValueBox extends CenteredSideValueBoxTransform {
        public ModeValueBox() {
            fromSide(Direction.NORTH);
        }

        @Override
        protected Vec3 getSouthLocation() {
            return VecHelper.voxelSpace(8, 4, 15.5);
        }

        @Override
        protected boolean isSideActive(BlockState state, Direction side) {
            return side.getAxis().isHorizontal();
        }
    }
}
