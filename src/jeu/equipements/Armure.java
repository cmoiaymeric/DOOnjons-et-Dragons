package jeu.equipements;

import jeu.entites.Statistiques;

public abstract class Armure extends Equipement {
    protected int _armure;
    protected Statistiques _bonus;

    public Armure(String nom, int armure, Statistiques bonus) {
        super(nom);
        _armure = armure;
        _bonus = bonus;
    }
}
