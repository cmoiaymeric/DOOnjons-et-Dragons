package jeu.sort;

import jeu.Statistiques;
import jeu.entites.personnages.Joueur;

public class ArmeMagique extends Sort{
    public ArmeMagique() {
        super("Arme Magique");
    }

    // Méthode pour lancer le sort
    public void lancerSort(Joueur j, int indiceArme) {
        j.ajouteStatsArme(indiceArme, new Statistiques(0,1,0,0,0), 1);
    }
}
