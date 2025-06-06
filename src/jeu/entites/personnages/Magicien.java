package jeu.entites.personnages;
import jeu.Statistiques;
import jeu.entites.personnages.races.*;
import jeu.entites.equipements.*;
import jeu.sort.ArmeMagique;
import jeu.sort.BoogieWoogie;
import jeu.sort.Guerison;

public class Magicien extends Joueur {
    private final static int PV = 12;

    public Magicien(String nom, Race race, Statistiques stats) {
        super(nom, "Magicien", race, stats);
        stats.setVie(PV);
        _pv=PV;

        ajoutInventaire(EnumEquipements.BATON.getEquipement());
        ajoutInventaire(EnumEquipements.FRONDE.getEquipement());
        ajouteSort(new Guerison());
        ajouteSort(new BoogieWoogie());
        ajouteSort(new ArmeMagique());

    }
}