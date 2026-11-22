package com.windwoif.equilibrium.content.recipe.chemical.chemicals;

import com.windwoif.equilibrium.content.recipe.chemical.Chemical;
import com.windwoif.equilibrium.content.recipe.chemical.structure.simpleMolecule.CentralAtomMolecule;

import java.util.List;

import static com.windwoif.equilibrium.content.recipe.chemical.Chemical.State.GAS;
import static com.windwoif.equilibrium.content.recipe.chemical.Chemical.lucent;
import static com.windwoif.equilibrium.content.recipe.chemical.chemicals.Chemicals._H;
import static com.windwoif.equilibrium.content.recipe.chemical.structure.atom.Atoms.*;
import static com.windwoif.equilibrium.content.recipe.chemical.structure.group.LonePair.LP;

public class Acids {
    public static final Chemical H2S_g = new Chemical(
            new CentralAtomMolecule(S, List.of(_H, _H, LP, LP)).register(),
            GAS, lucent, -20600, 205.8f, 34.2f, 22.414f).register();

    public static final Chemical HCl_g = new Chemical(
            new CentralAtomMolecule(Cl, List.of(_H, LP, LP, LP)).register(),
            GAS, lucent, -92300, 186.9f, 34.2f, 22.414f).register();
}
