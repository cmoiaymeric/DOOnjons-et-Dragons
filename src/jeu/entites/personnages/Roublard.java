package jeu.entites.personnages;
import jeu.Statistiques;
import jeu.entites.personnages.races.*;
import jeu.entites.equipements.*;
import jeu.De;

public class Roublard extends Joueur {
    private final static int PV = 16;

    public Roublard(String nom, Race race, Statistiques stats) {
        super(nom, "Roublard", race, stats);
        stats.setVie(PV);
        _pv=PV;

        ajoutInventaire(new ArmeLourde("Rapière", new De(8)));
        ajoutInventaire(new ArmeDistance("Arc court",new De(6),16));

    }
}