package jeu.entites.personnages;
import jeu.Statistiques;
import jeu.entites.personnages.races.*;
import jeu.entites.equipements.*;
import jeu.De;

public class Magicien extends Joueur {
    private final static int PV = 12;

    public Magicien(String nom, Race race, Statistiques stats) {
        super(nom, "Magicien", race, stats);
        stats.setVie(PV);
        _pv=PV;

        ajoutInventaire(new ArmeLegere("Bâton", new De(6)));
        ajoutInventaire(new ArmeDistance("Fronde",new De(4),6));

    }
}