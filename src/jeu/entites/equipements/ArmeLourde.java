package jeu.entites.equipements;

import jeu.Statistiques;
import jeu.De;

public class ArmeLourde extends Arme{
    public ArmeLourde(String nom, int facesDe, int nombreDe) {
        super(nom, facesDe, nombreDe, 1, new Statistiques(0,4,0,-2,0));

    }
}
