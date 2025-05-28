package jeu.entites.equipements;

import jeu.entites.Entite;

public abstract class Equipement extends Entite {
    protected TypesEquipement _type;

    public Equipement(String nom, TypesEquipement type) {
        super(nom);
        _type = type;
    }

    public TypesEquipement getType() {
        return _type;
    }
}
