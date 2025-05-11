package jeu.equipements;

import jeu.De;
import jeu.entites.Statistiques;

public class ArmeLegere extends Arme {
    public ArmeLegere(String nom, De degats) {
        super(nom, degats, 1, new Statistiques());
    }
}
