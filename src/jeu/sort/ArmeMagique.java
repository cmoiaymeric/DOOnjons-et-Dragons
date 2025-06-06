package jeu.sort;

import jeu.Statistiques;
import jeu.entites.EnumEntites;
import jeu.entites.personnages.Joueur;
import jeu.entites.personnages.Personnage;

public class ArmeMagique extends Sort{
    public ArmeMagique() {
        super("Arme Magique",0);
    }

    // Méthode pour lancer le sort
    public String lancerSort(Personnage personnage, Personnage personnageCible, int indiceArme) {
        if (personnageCible.getTypeEntite() == EnumEntites.JOUEUR) {
            ((Joueur)personnageCible).ajouteStatsArme(indiceArme, new Statistiques(0, 1, 1, 0, 0), 1);
            return "Vous avez amélioré un équipement de "+personnageCible.getNom();
        }
        return "Le sort a échoué, "+personnageCible.getNom()+" n'a pas d'équipement";
    }

    @Override
    public String getIndication() {
        return "Entrez l'indice de l'arme à améliorer";
    }
}
