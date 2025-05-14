package jeu.entites.equipements;

import jeu.Statistiques;

public class ArmureLegere extends Armure{
    public ArmureLegere(String nom, int armure) {
        super(nom, armure, new Statistiques());
    }
}
