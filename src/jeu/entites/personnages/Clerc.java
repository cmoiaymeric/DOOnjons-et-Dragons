package jeu.entites.personnages;
import jeu.Statistiques;
import jeu.entites.personnages.races.*;
import jeu.entites.equipements.*;
import jeu.De;

public class Clerc extends Joueur {
    private final static int PV = 16;

    public Clerc(String nom, Race race, Statistiques stats) {
        super(nom,"Clerc", race, stats);
        stats.setVie(PV);
        _pv=PV;

        ajoutInventaire(new ArmureLegere("Armure d'écailles",9));
        ajoutInventaire(new ArmeLegere("Masse d'arme",new De(6)));
        ajoutInventaire(new ArmeDistance("Arbalète légère",new De(8),16));

    }
}