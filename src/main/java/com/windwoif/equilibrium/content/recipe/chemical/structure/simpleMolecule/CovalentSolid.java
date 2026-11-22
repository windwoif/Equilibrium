package com.windwoif.equilibrium.content.recipe.chemical.structure.simpleMolecule;

import com.windwoif.equilibrium.content.recipe.chemical.structure.Structure;
import com.windwoif.equilibrium.content.recipe.chemical.structure.atom.Atom;

import java.util.Map;

public class CovalentSolid extends Structure<CovalentSolid> {
    public static final String TYPE = "covalent_solid";

    private final Map<Atom, Integer> atoms;

    public CovalentSolid(Map<Atom, Integer> atoms, String name,
                         int enthalpy, float entropy, float molarHeatCapacity, float molarVolume) {
        super(calcMass(atoms), name, enthalpy, entropy, molarHeatCapacity, molarVolume);
        this.atoms = Map.copyOf(atoms);
    }

    private static float calcMass(Map<Atom, Integer> atoms) {
        return (float) atoms.entrySet().stream()
                .mapToDouble(e -> e.getKey().molarMass() * e.getValue()).sum();
    }

    @Override
    public Map<Atom, Integer> getAtoms() {
        return atoms;
    }

    @Override
    protected String typeId() {
        return TYPE;
    }
}
