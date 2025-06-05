package jeu.entites.personnages;
import jeu.Statistiques;
import jeu.entites.personnages.races.*;
import jeu.entites.equipements.*;

public class Roublard extends Joueur {
    private final static int PV = 16;

    public Roublard(String nom, Race race, Statistiques stats) {
        super(nom, "Roublard", race, stats);
        stats.setVie(PV);
        _pv=PV;

        ajoutInventaire(EnumEquipements.RAPIERE.getEquipement());
        ajoutInventaire(EnumEquipements.ARC_COURT.getEquipement());

    }
}