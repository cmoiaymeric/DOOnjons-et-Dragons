package jeu.entites.equipements;

import jeu.De;
import jeu.Statistiques;

public class ArmeLegere extends Arme {
    public ArmeLegere(String nom, int facesDe, int nombreDe) {
        super(nom, facesDe, nombreDe,1, new Statistiques());
    }
}
