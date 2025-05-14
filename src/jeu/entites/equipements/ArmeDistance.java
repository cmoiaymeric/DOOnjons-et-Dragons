package jeu.entites.equipements;

import jeu.De;
import jeu.Statistiques;

public class ArmeDistance extends Arme {
    public ArmeDistance(String nom, De degats, int portee) {
        super(nom, degats, portee, new Statistiques());
    }
}
