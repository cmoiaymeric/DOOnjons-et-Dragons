package jeu.equipements;

import jeu.De;
import jeu.entites.Statistiques;

public class ArmeLegere extends Arme {
    public ArmeLegere(String nom, De degats, int portee) {
        super(nom, degats, portee, new Statistiques());
    }
}
