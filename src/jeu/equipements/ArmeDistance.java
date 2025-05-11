package jeu.equipements;

import jeu.De;
import jeu.entites.Statistiques;

public class ArmeDistance extends Arme {
    public ArmeDistance(String nom, De degats, int portee) {
        super(nom, degats, portee, new Statistiques());
    }
}
