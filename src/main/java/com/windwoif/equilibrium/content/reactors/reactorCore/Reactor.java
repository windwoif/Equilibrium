package com.windwoif.equilibrium.content.reactors.reactorCore;

import com.windwoif.equilibrium.content.recipe.chemical.Chemical;
import com.windwoif.equilibrium.content.recipe.chemical.structure.Structure;
import com.windwoif.equilibrium.content.recipe.reaction.Reaction;
import com.windwoif.equilibrium.content.recipe.reaction.generator.ReactionBuilder;
import com.windwoif.equilibrium.dimension.Atmosphere;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Reactor extends Container {

    private float generatedHeat = 0;

    private List<Reaction> usableReactions = new ArrayList<>();

    public Reactor(int height, int area, Atmosphere atmosphere, long heatCapacity) {
        super(height, area, atmosphere, heatCapacity);
    }

    public void tick(float timeStep) {
        tick();
        updateUsableReactions();
        liftTemperature(generatedHeat);
        generatedHeat = 0;
        react(timeStep * 0.1f);//TODO
        updateTemp();
        react(timeStep * 0.9f);
        heat += generatedHeat;
        tick();
        updateFlowSystem();
    }

    private void react(float timeStep) {
        Map<Chemical, Long> finalChange = getFinalChange(getTotalReactPlan(timeStep));
        finalChange.forEach(this::changeChemical);
        generatedHeat -= finalChange.entrySet().stream()
                .mapToLong(entry -> entry.getKey().enthalpy() * entry.getValue() / 1000)
                .sum();
    }

    private Map<Reaction, Double> getReactPlan(List<Reaction> stepReactions, float time) {
        return stepReactions.stream()
                .map(reaction -> Map.entry(reaction, computeDelta(reaction, time)))
                .filter(e -> {
                    double v = e.getValue();
                    return v != 0.0 && Double.isFinite(v);
                })
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a
                ));
    }

    private double computeDelta(Reaction reaction, float time) {
        double k_forwardRate = reaction.calculateRateConstant(getTemperature());
        double equilibrium   = reaction.getEq(getTemperature());
        double forwardRate   = calculatePartRate(k_forwardRate, reaction.getReactants());
        double backwardRate  = calculatePartRate(k_forwardRate / equilibrium, reaction.getProducts());

        double volumeFactor = switch (reaction.state) {
            case LIQUID_NONPOLAR -> getContentVolume(Chemical.State.LIQUID_NONPOLAR);
            case LIQUID_POLAR    -> getContentVolume(Chemical.State.LIQUID_POLAR);
            case GAS             -> getContentVolume(Chemical.State.GAS);
            case SOLID           -> getContentVolume(Chemical.State.SOLID);
            case SURFACE         -> Area * 1000;
        };

        return (forwardRate - backwardRate) * time * volumeFactor;
    }

    private double calculatePartRate(double baseRate, Map<Chemical, Integer> components) {
        return components.entrySet().stream()
                .mapToDouble(entry -> Math.pow(getConcentration(entry.getKey()), entry.getValue()))
                .reduce(baseRate, (a, b) -> a * b);
    }

    private Map<Chemical, Double> getTotalChange(@NotNull Map<Reaction, Double> reactPlan){
        return reactPlan.entrySet().stream()
                .flatMap(reactionEntry -> reactionEntry.getKey().getTotalReaction().entrySet().stream()
                        .map(entry -> Map.entry(entry.getKey(), entry.getValue() * reactionEntry.getValue())))
                .collect(Collectors.groupingBy(Map.Entry::getKey,
                        Collectors.summingDouble(Map.Entry::getValue)));
    }
    private Map<Chemical, Long> getFinalChange(@NotNull Map<Reaction, Long> reactPlan){
        return reactPlan.entrySet().stream()
                .flatMap(reactionEntry -> reactionEntry.getKey().getTotalReaction().entrySet().stream()
                        .map(entry -> Map.entry(entry.getKey(), entry.getValue() * reactionEntry.getValue())))
                .collect(Collectors.groupingBy(Map.Entry::getKey,
                        Collectors.summingLong(Map.Entry::getValue)));
    }

    @Nullable
    private Map.Entry<Chemical, Double> getLackingChemical(@NotNull Map<Reaction, Double> reactPlan, Map<Reaction, Double> accumulatedPlan) {
        Map<Chemical, Double> accumulatedChange = getTotalChange(accumulatedPlan);
        return getTotalChange(reactPlan).entrySet().stream()
                .filter(entry -> entry.getValue() < 0)
                .map(entry -> {
                    Chemical chem = entry.getKey();
                    double needed = -entry.getValue();
                    double alreadyUsed = -accumulatedChange.getOrDefault(chem, 0.0);
                    double available = getChemicalAmount(chem) - alreadyUsed;
                    double ratio = available / needed;
                    return Map.entry(chem, ratio);
                })
                .filter(entry -> entry.getValue() < 1)
                .min(Map.Entry.comparingByValue()).orElse(null);
    }

    private Map<Reaction, Double> getNewReactPlan(Map.Entry<Chemical, Double> lackingChemical, Map<Reaction, Double> currentReactPlan){
        return currentReactPlan.entrySet().stream()
                .filter(entry -> entry.getValue() != 0)
                .filter(entry -> !(entry.getValue() > 0 ?
                        entry.getKey().getReactants().containsKey(lackingChemical.getKey()) :
                        entry.getKey().getProducts().containsKey(lackingChemical.getKey())))
                .map(entry -> Map.entry(entry.getKey(), entry.getValue() * (1 - lackingChemical.getValue())))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    private Map<Reaction, Double> collectReactSteps(Map<Reaction, Double> currentReactPlan, Map<Reaction, Double> reactPlan, Double ratio){
        return Stream.concat(currentReactPlan.entrySet().stream(), reactPlan.entrySet().stream()
                        .map(chemicalEntry -> Map.entry(chemicalEntry.getKey(),
                                chemicalEntry.getValue() * ratio)
                        )
                )
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        Double::sum
                ));
    }

    public Map<Reaction, Long> getTotalReactPlan(float time){
        Map<Reaction, Double> totalReactPlan = new HashMap<>();
        Map<Reaction, Double> reactPlan = getReactPlan(usableReactions, time);

        for (int i = 0; i < usableReactions.size(); i++) {
            Map.Entry<Chemical, Double> lackingChemical = getLackingChemical(reactPlan, totalReactPlan);

            if (lackingChemical == null) {
                totalReactPlan = collectReactSteps(totalReactPlan, reactPlan, 1.0);
                break;
            }
            totalReactPlan = collectReactSteps(totalReactPlan, reactPlan, lackingChemical.getValue());
            reactPlan = getNewReactPlan(lackingChemical, reactPlan);
        }
        return totalReactPlan.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> (long)(entry.getValue() * 1000)
                ));
    }

    private Set<Chemical> lastChemicals = new HashSet<>();

    private void updateUsableReactions() {
        Set<Chemical> current = getContents();
        if (current.equals(lastChemicals)) return;
        lastChemicals = new HashSet<>(current);
        Stream<Reaction> structureReactions = current.stream()
                .map(Chemical::structure)
                .distinct()
                .map(Structure::getReactions)
                .filter(Optional::isPresent)
                .flatMap(reactions -> reactions.get().stream());
        usableReactions = Stream.concat(
                        Stream.concat(Reaction.getReactions(current), structureReactions),
                        ReactionBuilder.buildFrom(lastChemicals))
                .distinct()
                .filter(reaction -> {
                    boolean allReactants = current.containsAll(reaction.getReactants().keySet());
                    boolean allProducts = current.containsAll(reaction.getProducts().keySet());
                    return allReactants || allProducts;
                })
                .collect(Collectors.toList());
    }

    public void light() {
        generatedHeat += 25 * calculateHeatCapacity();
    }

    public boolean isBurning() {
        return generatedHeat/calculateHeatCapacity() > 10;
    }
}