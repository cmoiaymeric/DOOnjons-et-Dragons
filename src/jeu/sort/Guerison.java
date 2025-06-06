package jeu.sort;

import jeu.De;
import jeu.entites.personnages.Joueur;
import jeu.entites.personnages.Personnage;

public class Guerison extends Sort{

    public Guerison() {
        super("Guerison",10);
    }

    @Override
    public String lancerSort(Personnage personnage, Personnage personnageCible, int resultatJet) {
        int pointsDeVie = personnageCible.getPv();
        int pointsDeVieMax = personnageCible.getStats().getVie();
        int pointsGueris = resultatJet;

        if (pointsDeVie + pointsGueris > pointsDeVieMax) {
            pointsGueris = pointsDeVieMax - pointsDeVie;
        }

        personnageCible.setPv(pointsDeVie + pointsGueris);
        return personnageCible.getNom()+" a été soigné de "+pointsGueris+" PV";
    }
}
