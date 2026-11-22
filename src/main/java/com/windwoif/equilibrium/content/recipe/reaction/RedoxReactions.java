package com.windwoif.equilibrium.content.recipe.reaction;

import com.windwoif.equilibrium.content.recipe.chemical.chemicals.Elements;
import com.windwoif.equilibrium.content.recipe.chemical.chemicals.Oxides;

import java.util.Map;

import static com.windwoif.equilibrium.content.recipe.reaction.Reaction.State.*;

public class RedoxReactions {
    public static void init() {}

    static {
        new Reaction(
                Map.of(Elements.H2_g, 2, Elements.O2_g, 1), Elements.H2_g,
                Map.of(Oxides.H2O_g, 2), Oxides.H2O_g,
                40000.0, 1.0e8, GAS
        );

        new Reaction(
                Map.of(Elements.C_s, 1, Elements.O2_g, 1), Elements.C_s,
                Map.of(Oxides.CO2_g, 1), Oxides.CO2_g,
                120000.0, 1.0e8, SURFACE
        );

        new Reaction(
                Map.of(Elements.C_s, 2, Elements.O2_g, 1), Elements.C_s,
                Map.of(Oxides.CO_g, 2), Oxides.CO_g,
                150000.0, 1.0e6, SURFACE
        );

        new Reaction(
                Map.of(Elements.S_s, 1, Elements.O2_g, 1), Elements.S_s,
                Map.of(Oxides.SO2_g, 1), Oxides.SO2_g,
                80000.0, 1.0e6, SURFACE
        );

        new Reaction(
                Map.of(Elements.Mg_s, 2, Elements.O2_g, 1), Elements.Mg_s,
                Map.of(Oxides.MgO_s, 2), Oxides.MgO_s,
                150000.0, 1.0e7, SURFACE
        );

        new Reaction(
                Map.of(Elements.Fe_s, 4, Elements.O2_g, 3), Elements.Fe_s,
                Map.of(Oxides.Fe2O3_s, 2), Oxides.Fe2O3_s,
                160000.0, 1.0e7, SURFACE
        );

        new Reaction(
                Map.of(Elements.Cu_s, 2, Elements.O2_g, 1), Elements.Cu_s,
                Map.of(Oxides.CuO_s, 2), Oxides.CuO_s,
                130000.0, 1.0e6, SURFACE
        );

        new Reaction(
                Map.of(Elements.Zn_s, 2, Elements.O2_g, 1), Elements.Zn_s,
                Map.of(Oxides.ZnO_s, 2), Oxides.ZnO_s,
                140000.0, 1.0e6, SURFACE
        );

        new Reaction(
                Map.of(Elements.Al_s, 4, Elements.O2_g, 3), Elements.Al_s,
                Map.of(Oxides.Al2O3_s, 2), Oxides.Al2O3_s,
                150000.0, 1.0e7, SURFACE
        );

        new Reaction(
                Map.of(Oxides.CO_g, 2, Elements.O2_g, 1), Oxides.CO_g,
                Map.of(Oxides.CO2_g, 2), Oxides.CO2_g,
                50000.0, 1.0e8, GAS
        );
    }
}