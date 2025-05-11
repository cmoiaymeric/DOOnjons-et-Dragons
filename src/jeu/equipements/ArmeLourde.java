package jeu.equipements;

import jeu.entites.Statistiques;
import jeu.De;

public class ArmeLourde extends Arme{
    public ArmeLourde(String nom, De degats) {
        super(nom, degats, 1, new Statistiques(0,4,0,-2,0));

    }
}
