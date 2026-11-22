package com.windwoif.equilibrium.content.recipe.chemical.chemicals;

import com.windwoif.equilibrium.content.recipe.chemical.Chemical;
import com.windwoif.equilibrium.content.recipe.chemical.structure.group.SingleAtomGroup;
import com.windwoif.equilibrium.content.recipe.chemical.structure.simpleMolecule.CentralAtomMolecule;

import java.util.List;

import static com.windwoif.equilibrium.content.recipe.chemical.Chemical.State.*;
import static com.windwoif.equilibrium.content.recipe.chemical.Chemical.lucent;
import static com.windwoif.equilibrium.content.recipe.chemical.structure.BondType.*;
import static com.windwoif.equilibrium.content.recipe.chemical.structure.atom.Atoms.*;

public class Elements {
    public static void init() {}

    public static final Chemical H2_g = new Chemical(
            new CentralAtomMolecule(H, List.of(new SingleAtomGroup(SINGLE, H))).register(),
            GAS, lucent, 0, 130.68f, 28.8f, 22.414f).register();

    public static final Chemical N2_g = new Chemical(
            new CentralAtomMolecule(N, List.of(new SingleAtomGroup(TRIPLE, N))).register(),
            GAS, lucent, 0, 191.61f, 29.1f, 22.414f).register();

    public static final Chemical O2_g = new Chemical(
            new CentralAtomMolecule(O, List.of(new SingleAtomGroup(DOUBLE, O))).register(),
            GAS, lucent, 0, 205.15f, 29.4f, 22.414f).register();

    public static final Chemical F2_g = new Chemical(
            new CentralAtomMolecule(F, List.of(new SingleAtomGroup(SINGLE, F))).register(),
            GAS, lucent, 0, 202.79f, 31.3f, 22.414f).register();

    public static final Chemical Cl2_g = new Chemical(
            new CentralAtomMolecule(Cl, List.of(new SingleAtomGroup(SINGLE, Cl))).register(),
            GAS, 0x4400FF00, 0, 223.08f, 33.9f, 22.414f).register();

    public static final Chemical Br2_l = new Chemical(
            new CentralAtomMolecule(Br, List.of(new SingleAtomGroup(SINGLE, Br))).register(),
            LIQUID_POLAR, 0x888B0000, 0, 152.23f, 36.0f, 0.0515f).register();

    public static final Chemical I2_s = new Chemical(
            I, SOLID, 0xFF800080, 0, 116.14f, 36.9f, 0.05145f).register();
    public static final Chemical C_s = new Chemical(
            C, SOLID, 0xFF303030, 0, 5.74f, 8.5f, 0.00531f).register();
    public static final Chemical Si_s = new Chemical(
            Si, SOLID, 0xFFA0A0A0, 0, 18.82f, 20.0f, 0.01205f).register();
    public static final Chemical S_s = new Chemical(
            S, SOLID, 0xFFFFFF00, 0, 32.1f, 22.8f, 0.0155f).register();
    public static final Chemical P_s = new Chemical(
            P, SOLID, 0xFFD0B000, 0, 41.1f, 23.8f, 0.0170f).register();

    public static final Chemical Li_s = new Chemical(Li, SOLID, 0xFFC0C0C0, 0, 29.1f, 24.8f, 0.0130f).register();
    public static final Chemical Na_s = new Chemical(Na, SOLID, 0xFFC0C0C0, 0, 51.3f, 28.2f, 0.0237f).register();
    public static final Chemical K_s  = new Chemical(K,  SOLID, 0xFFC0C0C0, 0, 64.7f, 29.6f, 0.0457f).register();
    public static final Chemical Rb_s = new Chemical(Rb, SOLID, 0xFFC0C0C0, 0, 76.8f, 31.1f, 0.0559f).register();
    public static final Chemical Cs_s = new Chemical(Cs, SOLID, 0xFFC0C0C0, 0, 85.2f, 32.2f, 0.0707f).register();
    public static final Chemical Mg_s = new Chemical(Mg, SOLID, 0xFFC0C0C0, 0, 32.7f, 24.9f, 0.0140f).register();
    public static final Chemical Ca_s = new Chemical(Ca, SOLID, 0xFFC0C0C0, 0, 41.4f, 25.9f, 0.0259f).register();
    public static final Chemical Ba_s = new Chemical(Ba, SOLID, 0xFFC0C0C0, 0, 62.5f, 28.1f, 0.0382f).register();
    public static final Chemical Al_s = new Chemical(Al, SOLID, 0xFFC0C0C0, 0, 28.3f, 24.2f, 0.0100f).register();
    public static final Chemical Cr_s = new Chemical(Cr, SOLID, 0xFFC0C0C0, 0, 23.8f, 23.3f, 0.00727f).register();
    public static final Chemical Mn_s = new Chemical(Mn, SOLID, 0xFFC0C0C0, 0, 32.0f, 26.3f, 0.00762f).register();
    public static final Chemical Fe_s = new Chemical(Fe, SOLID, 0xFFC0C0C0, 0, 27.3f, 25.1f, 0.00709f).register();
    public static final Chemical Co_s = new Chemical(Co, SOLID, 0xFFC0C0C0, 0, 30.0f, 24.8f, 0.00662f).register();
    public static final Chemical Ni_s = new Chemical(Ni, SOLID, 0xFFC0C0C0, 0, 29.9f, 26.1f, 0.00659f).register();
    public static final Chemical Cu_s = new Chemical(Cu, SOLID, 0xFFFF7800, 0, 33.2f, 24.4f, 0.00709f).register();
    public static final Chemical Zn_s = new Chemical(Zn, SOLID, 0xFFC0C0C0, 0, 41.6f, 25.4f, 0.00916f).register();
    public static final Chemical Sn_s = new Chemical(Sn, SOLID, 0xFFC0C0C0, 0, 51.5f, 27.0f, 0.01624f).register();
    public static final Chemical Pb_s = new Chemical(Pb, SOLID, 0xFFC0C0C0, 0, 64.8f, 26.4f, 0.01827f).register();
    public static final Chemical Ag_s = new Chemical(Ag, SOLID, 0xFFC0C0C0, 0, 42.6f, 25.4f, 0.01028f).register();
    public static final Chemical W_s  = new Chemical(W,  SOLID, 0xFFC0C0C0, 0, 32.6f, 24.3f, 0.00955f).register();
    public static final Chemical Pt_s = new Chemical(Pt, SOLID, 0xFFC0C0C0, 0, 41.6f, 25.9f, 0.00910f).register();
    public static final Chemical Au_s = new Chemical(Au, SOLID, 0xFFFFD700, 0, 47.4f, 25.4f, 0.01019f).register();

    public static final Chemical Hg_l = new Chemical(
            Hg, LIQUID_POLAR, 0xFFC0C0C0, 0, 75.9f, 27.9f, 0.01482f).register();
}