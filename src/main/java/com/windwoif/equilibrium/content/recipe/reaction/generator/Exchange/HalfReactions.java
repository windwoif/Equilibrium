package com.windwoif.equilibrium.content.recipe.reaction.generator.Exchange;

import com.windwoif.equilibrium.content.recipe.chemical.Chemical;
import com.windwoif.equilibrium.content.recipe.chemical.structure.atom.Atom;

import java.util.Map;

import static com.windwoif.equilibrium.content.recipe.chemical.chemicals.Acids.H2S_g;
import static com.windwoif.equilibrium.content.recipe.chemical.chemicals.Acids.HCl_g;
import static com.windwoif.equilibrium.content.recipe.chemical.chemicals.Elements.*;
import static com.windwoif.equilibrium.content.recipe.chemical.chemicals.Oxides.*;
import static com.windwoif.equilibrium.content.recipe.chemical.chemicals.Salts.*;
import static com.windwoif.equilibrium.content.recipe.chemical.structure.atom.Atoms.*;

public class HalfReactions {
    public static void init() {
        ExchangeBuilder.register(O);
        ExchangeBuilder.register(S);
        ExchangeBuilder.register(Cl);
        ExchangeBuilder.register(Br);
        ExchangeBuilder.register(I);

        attach(Fe2O3_s, Fe_s, 2, O);
        attach(Fe3O4_s, Fe_s, 3, O);
        attach(Cr2O3_s, Cr_s, 2, O);
        attach(MnO2_s,  Mn_s, 1, O);
        attach(CuO_s,   Cu_s, 1, O);
        attach(ZnO_s,   Zn_s, 1, O);
        attach(PbO_s,   Pb_s, 1, O);
        attach(SnO2_s,  Sn_s, 1, O);
        attach(NiO_s,   Ni_s, 1, O);
        attach(CoO_s,   Co_s, 1, O);

        attach(H2O_g,   H2_g, 1, O);
        attach(CO2_g,   CO_g,    1, O);
        attach(CO_g,    C_s,  1, O);
        attach(SO2_g,   S_s,  1, O);
        attach(SO3_g,   SO2_g,   1, O);
        attach(NO2_g,   N2_g, 1, O);

        attach(Al2O3_s, Al_s, 2, O);
        attach(MgO_s,   Mg_s, 1, O);
        attach(CaO_s,   Ca_s, 1, O);
        attach(SiO2_s,  Si_s, 1, O);

        attach(ZnS_s,  Zn_s, 1, S);
        attach(CuS_s,  Cu_s, 1, S);
        attach(PbS_s,  Pb_s, 1, S);
        attach(FeS_s,  Fe_s, 1, S);
        attach(Ag2S_s, Ag_s, 2, S);
        attach(H2S_g, H2_g, 1, S);
        attach(Na2S_s, Na_s, 2, S);

        attach(FeCl2_s, Fe_s, 1, Cl);
        attach(FeCl3_s, Fe_s, 1, Cl);
        attach(CuCl2_s, Cu_s, 1, Cl);
        attach(ZnCl2_s, Zn_s, 1, Cl);
        attach(PbCl2_s, Pb_s, 1, Cl);
        attach(AgCl_s,  Ag_s, 1, Cl);
        attach(NaCl_s,  Na_s, 1, Cl);
        attach(KCl_s,   K_s,  1, Cl);
        attach(HCl_g,  H2_g, 2, Cl);

        attach(NaBr_s,  Na_s, 1, Br);
        attach(KBr_s,   K_s,  1, Br);
        attach(CuBr2_s, Cu_s, 1, Br);

        attach(NaI_s,  Na_s, 1, I);
        attach(KI_s,   K_s,  1, I);
        attach(PbI2_s, Pb_s, 1, I);
    }

    private static HalfReaction attach(Chemical compound, Chemical reducedForm,
                                       int reducedCount, Atom carrier) {
        HalfReaction r = new HalfReaction(
                Map.of(compound, 1),
                Map.of(reducedForm, reducedCount),
                carrier);
        compound.structure().feature(r);
        reducedForm.structure().feature(r);
        return r;
    }
}