package jeu.entites.personnages;
import jeu.ListeEntites;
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

        ajoutInventaire(ListeEntites.getEquipement("bâton"));
        ajoutInventaire(ListeEntites.getEquipement("fronde"));

    }
}