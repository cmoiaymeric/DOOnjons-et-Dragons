package jeu.equipements;

import jeu.entites.Statistiques;

public class ArmureLegere extends Armure{
    public ArmureLegere(String nom, int armure) {
        super(nom, armure, new Statistiques());
    }
}
