package com.windwoif.equilibrium.content.recipe.chemical.chemicals;

import com.windwoif.equilibrium.content.recipe.chemical.Chemical;
import com.windwoif.equilibrium.content.recipe.chemical.structure.ionicCompund.IonicCompound;
import com.windwoif.equilibrium.content.recipe.chemical.structure.simpleMolecule.CentralAtomMolecule;
import com.windwoif.equilibrium.content.recipe.chemical.structure.simpleMolecule.CovalentSolid;

import java.util.List;
import java.util.Map;

import static com.windwoif.equilibrium.content.recipe.chemical.Chemical.State.*;
import static com.windwoif.equilibrium.content.recipe.chemical.Chemical.lucent;
import static com.windwoif.equilibrium.content.recipe.chemical.chemicals.Chemicals._H;
import static com.windwoif.equilibrium.content.recipe.chemical.chemicals.Chemicals.__O;
import static com.windwoif.equilibrium.content.recipe.chemical.chemicals.Ions.*;
import static com.windwoif.equilibrium.content.recipe.chemical.structure.atom.Atoms.*;
import static com.windwoif.equilibrium.content.recipe.chemical.structure.group.LonePair.LP;

public class Oxides {
    public static void init() {}

    static final CentralAtomMolecule WATER_STRUCTURE = new CentralAtomMolecule(
            O, List.of(_H, _H, LP, LP)).register();
    public static final Chemical H2O_l = new Chemical(
            WATER_STRUCTURE, LIQUID_POLAR, 0x66FFFFFF,
            -285830, 69.95f, 75.3f, 0.0180f).register();
    public static final Chemical H2O_g = new Chemical(
            WATER_STRUCTURE, GAS, lucent,
            -241820, 188.83f, 33.6f, 22.414f).register();
    public static final Chemical H2O_s = new Chemical(
            WATER_STRUCTURE, SOLID, 0x88D9FFFF,
            -292720, 44.7f, 38.0f, 0.0196f).register();

    public static final Chemical CO_g = new Chemical(
            new CentralAtomMolecule(C, List.of(__O)).register(),
            GAS, lucent, -110500, 197.7f, 29.1f, 22.414f).register();

    public static final Chemical CO2_g = new Chemical(
            new CentralAtomMolecule(C, List.of(__O, __O)).register(),
            GAS, lucent, -393500, 213.8f, 37.1f, 22.414f).register();

    public static final Chemical SO2_g = new Chemical(
            new CentralAtomMolecule(S, List.of(__O, __O, LP)).register(),
            GAS, 0x44FFFF00, -296800, 248.2f, 39.9f, 22.414f).register();

    public static final Chemical SO3_g = new Chemical(
            new CentralAtomMolecule(S, List.of(__O, __O, __O)).register(),
            GAS, lucent, -395700, 256.8f, 50.7f, 22.414f).register();

    public static final Chemical NO2_g = new Chemical(
            new CentralAtomMolecule(N, List.of(__O, __O, LP)).register(),
            GAS, 0x88A0522D, 33200, 240.1f, 37.2f, 22.414f).register();


    public static final Chemical Li2O_s = new Chemical(
            new IonicCompound(Li$, O2__, -597900, 37.6f, 75.0f, 0.0254f).register(),
            SOLID, 0xFFF5F5F5).register();
    public static final Chemical Na2O_s = new Chemical(
            new IonicCompound(Na$, O2__, -414200, 75.0f, 105.0f, 0.0420f).register(),
            SOLID, 0xFFF5F5F5).register();
    public static final Chemical K2O_s = new Chemical(
            new IonicCompound(K$, O2__, -363200, 94.1f, 105.0f, 0.0640f).register(),
            SOLID, 0xFFFFFACD).register();
    public static final Chemical MgO_s = new Chemical(
            new IonicCompound(Mg2$, O2__, -601600, 26.9f, 37.2f, 0.0113f).register(),
            SOLID, 0xFFF5F5F5).register();
    public static final Chemical CaO_s = new Chemical(
            new IonicCompound(Ca2$, O2__, -635100, 38.1f, 42.3f, 0.0168f).register(),
            SOLID, 0xFFF5F5F5).register();
    public static final Chemical BaO_s = new Chemical(
            new IonicCompound(Ba2$, O2__, -553500, 70.3f, 47.3f, 0.0260f).register(),
            SOLID, 0xFFF5F5F5).register();
    public static final Chemical Al2O3_s = new Chemical(
            new IonicCompound(Al3$, O2__, -1675700, 50.9f, 79.0f, 0.0258f).register(),
            SOLID, 0xFFF5F5F5).register();
    public static final Chemical Cr2O3_s = new Chemical(
            new IonicCompound(Cr3$, O2__, -1139700, 81.2f, 118.7f, 0.0291f).register(),
            SOLID, 0xFF1E5A1E).register();
    public static final Chemical MnO2_s = new Chemical(
            new IonicCompound(Mn2$, O2__, -520000, 53.1f, 54.1f, 0.0173f).register(),
            SOLID, 0xFF222222).register();
    public static final Chemical FeO_s = new Chemical(
            new IonicCompound(Fe2$, O2__, -272000, 60.8f, 48.3f, 0.0120f).register(),
            SOLID, 0xFF333333).register();
    public static final Chemical Fe2O3_s = new Chemical(
            new IonicCompound(Fe3$, O2__, -824200, 87.4f, 103.9f, 0.0305f).register(),
            SOLID, 0xFF8B0000).register();
    public static final Chemical Fe3O4_s = new Chemical(
            new IonicCompound(Map.of(Fe2$, 1, Fe3$, 2, O2__, 4),
                    -1118400, 146.4f, 143.4f, 0.0448f).register().rename("Fe₃O₄"),
            SOLID, 0xFF222222).register();
    public static final Chemical CoO_s = new Chemical(
            new IonicCompound(Co2$, O2__, -237900, 53.0f, 55.0f, 0.0116f).register(),
            SOLID, 0xFF6B8E23).register();
    public static final Chemical NiO_s = new Chemical(
            new IonicCompound(Ni2$, O2__, -239700, 38.0f, 37.0f, 0.0112f).register(),
            SOLID, 0xFF6B8E23).register();
    public static final Chemical CuO_s = new Chemical(
            new IonicCompound(Cu2$, O2__, -157300, 42.6f, 42.3f, 0.0126f).register(),
            SOLID, 0xFF222222).register();
    public static final Chemical ZnO_s = new Chemical(
            new IonicCompound(Zn2$, O2__, -350500, 43.6f, 40.3f, 0.0145f).register(),
            SOLID, 0xFFF5F5F5).register();
    public static final Chemical SnO2_s = new Chemical(
            new IonicCompound(Sn4$, O2__, -577600, 52.3f, 52.3f, 0.0217f).register(),
            SOLID, 0xFFF5F5F5).register();
    public static final Chemical PbO_s = new Chemical(
            new IonicCompound(Pb2$, O2__, -219000, 66.5f, 45.8f, 0.0234f).register(),
            SOLID, 0xFFDAA520).register();
    public static final Chemical Ag2O_s = new Chemical(
            new IonicCompound(Ag$, O2__, -31100, 121.3f, 65.7f, 0.0290f).register(),
            SOLID, 0xFF222222).register();

    public static final Chemical SiO2_s = new Chemical(
            new CovalentSolid(Map.of(Si, 1, O, 2), "SiO₂",
                    -910900, 41.8f, 44.6f, 0.0227f).register(),
            SOLID, 0xFFE8E8E8).register();
}