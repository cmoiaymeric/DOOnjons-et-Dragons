package jeu.entites.equipements;

import jeu.De;
import jeu.Statistiques;

public class ArmeDistance extends Arme {
    public ArmeDistance(String nom, int facesDe, int nombreDe, int portee) {
        super(nom, facesDe, nombreDe, portee, new Statistiques());
    }
}
