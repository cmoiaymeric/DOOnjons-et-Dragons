package jeu.entites.equipements;

import jeu.Statistiques;

public class Armure extends Equipement {
    protected int _armure;

    public Armure(String nom, int armure, Statistiques bonus) {
        super(nom, TypesEquipement.ARMURE, bonus);
        _armure = armure;
    }

    public int getArmrure() {
        return _armure;
    }
}
