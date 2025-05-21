package jeu.entites.personnages;
import jeu.ListeEntites;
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

        ajoutInventaire(ListeEntites.getEquipement("armure d'écailles"));
        ajoutInventaire(ListeEntites.getEquipement("masse d'arme"));
        ajoutInventaire(ListeEntites.getEquipement("arbalète légère"));

    }
}