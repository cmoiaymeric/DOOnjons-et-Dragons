package jeu.entites.personnages;
import jeu.Statistiques;
import jeu.entites.personnages.races.*;
import jeu.entites.equipements.*;
import jeu.sort.Guerison;

public class Clerc extends Joueur {
    private final static int PV = 16;

    public Clerc(String nom, Race race, Statistiques stats) {
        super(nom,"Clerc", race, stats);
        stats.setVie(PV);
        _pv=PV;

        ajoutInventaire(EnumEquipements.MASSE_ARME.getEquipement());
        ajoutInventaire(EnumEquipements.ARMURE_ECAILLES.getEquipement());
        ajoutInventaire(EnumEquipements.ARBALETE_LEGERE.getEquipement());
        ajouteSort(new Guerison());

    }
}