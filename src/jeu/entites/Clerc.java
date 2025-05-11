package jeu.entites;
import jeu.entites.races.*;
import jeu.equipements.*;
import jeu.De;

public class Clerc extends Personnage {
    private final static int PV = 16;

    public Clerc(String nom, Race race, Statistiques stats) {
        super(nom,"Clerc", race, stats);
        stats.setVie(PV);
        _pv=PV;

        ajoutInventaire(new ArmureLegere("armure d'écailles",9));
        ajoutInventaire(new ArmeLegere("masse d'arme",new De(6)));
        ajoutInventaire(new ArmeDistance("arbalète légère",new De(8),16));

    }
}