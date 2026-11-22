package com.windwoif.equilibrium.content.recipe.chemical.chemicals;

import com.windwoif.equilibrium.content.recipe.chemical.Chemical;
import com.windwoif.equilibrium.content.recipe.chemical.structure.ionicCompund.IonicCompound;

import static com.windwoif.equilibrium.content.recipe.chemical.Chemical.State.SOLID;
import static com.windwoif.equilibrium.content.recipe.chemical.chemicals.Ions.*;

public class Salts {
    public static void init() {}

    // ========== Cl ==========
    public static final Chemical NaCl_s  = new Chemical(new IonicCompound(Na$, Cl__).register(), SOLID).register();
    public static final Chemical KCl_s   = new Chemical(new IonicCompound(K$,  Cl__).register(), SOLID).register();
    public static final Chemical FeCl2_s = new Chemical(new IonicCompound(Fe2$, Cl__).register(), SOLID, 0x8877B077).register();
    public static final Chemical FeCl3_s = new Chemical(new IonicCompound(Fe3$, Cl__).register(), SOLID, 0x88C28A3A).register();
    public static final Chemical CuCl2_s = new Chemical(new IonicCompound(Cu2$, Cl__).register(), SOLID, 0x882979C1).register();
    public static final Chemical ZnCl2_s = new Chemical(new IonicCompound(Zn2$, Cl__).register(), SOLID).register();
    public static final Chemical PbCl2_s = new Chemical(new IonicCompound(Pb2$, Cl__).register(), SOLID).register();
    public static final Chemical AgCl_s  = new Chemical(new IonicCompound(Ag$,  Cl__).register(), SOLID).register();

    // ========== Br ==========
    public static final Chemical NaBr_s  = new Chemical(new IonicCompound(Na$, Br__).register(), SOLID).register();
    public static final Chemical KBr_s   = new Chemical(new IonicCompound(K$,  Br__).register(), SOLID).register();
    public static final Chemical CuBr2_s = new Chemical(new IonicCompound(Cu2$, Br__).register(), SOLID, 0x882979C1).register();
    public static final Chemical AgBr_s  = new Chemical(new IonicCompound(Ag$,  Br__).register(), SOLID, 0xFFFFFACD).register();

    // ========== I ==========
    public static final Chemical NaI_s  = new Chemical(new IonicCompound(Na$, I__).register(), SOLID).register();
    public static final Chemical KI_s   = new Chemical(new IonicCompound(K$,  I__).register(), SOLID).register();
    public static final Chemical PbI2_s = new Chemical(new IonicCompound(Pb2$, I__).register(), SOLID, 0xFFFFD700).register();
    public static final Chemical AgI_s  = new Chemical(new IonicCompound(Ag$,  I__).register(), SOLID, 0xFFFFFACD).register();

    // ========== S ==========
    public static final Chemical Na2S_s = new Chemical(new IonicCompound(Na$, S2__).register(), SOLID).register();
    public static final Chemical ZnS_s  = new Chemical(new IonicCompound(Zn2$, S2__).register(), SOLID, 0xFFF5F5DC).register();
    public static final Chemical FeS_s  = new Chemical(new IonicCompound(Fe2$, S2__).register(), SOLID, 0xFF222222).register();
    public static final Chemical CuS_s  = new Chemical(new IonicCompound(Cu2$, S2__).register(), SOLID, 0xFF222222).register();
    public static final Chemical PbS_s  = new Chemical(new IonicCompound(Pb2$, S2__).register(), SOLID, 0xFF222222).register();
    public static final Chemical Ag2S_s = new Chemical(new IonicCompound(Ag$, S2__).register(), SOLID, 0xFF222222).register();
}