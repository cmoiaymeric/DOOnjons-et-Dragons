package jeu.entites.equipements;

import jeu.Statistiques;

public class Armure extends Equipement {
    protected int _armure;
    protected Statistiques _bonus;

    public Armure(String nom, int armure, Statistiques bonus) {
        super(nom, TypesEquipement.ARMURE);
        _armure = armure;
        _bonus = bonus;
    }

    public Statistiques getBonus() {
        return _bonus;
    }

    public int getArmrure() {
        return _armure;
    }
}
