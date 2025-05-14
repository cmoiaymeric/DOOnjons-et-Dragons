package jeu.entites.equipements;

import jeu.Statistiques;

public class ArmureLourde extends Armure {
    public ArmureLourde(String nom, int armure) {
        super(nom, armure, new Statistiques(0,0,0,-4,0));
    }
}
