package jeu.sort;

import jeu.De;
import jeu.entites.personnages.Joueur;

public class Guerison extends Sort{

    public Guerison() {
        super("Guerison");
    }

    private int _faces = 10;

    public void lancerSort(Joueur joueur) {
        int pointsDeVie = joueur.getPv();
        int pointsDeVieMax = joueur.getStats().getVie();
        int pointsGueris = De.lancer(_faces, 1);

        if (pointsDeVie + pointsGueris > pointsDeVieMax) {
            pointsGueris = pointsDeVieMax - pointsDeVie;
        }

        joueur.setPv(pointsDeVie + pointsGueris);
    }
}
