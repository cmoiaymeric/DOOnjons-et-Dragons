package jeu.sort;

import jeu.entites.personnages.Personnage;

public abstract class Sort {

    protected String _nom;
    protected Integer _facesDe;  // Nombre de faces du dé à lancer pour le sort, 0 si l'user choisi la valeur, null s'il n'y a rien à faire

    public Sort(String nom, Integer facesDe){
        this._nom = nom;
        this._facesDe = facesDe;
    }

    public String getNom() {return _nom;}
    public Integer getFacesDe() {return _facesDe;}      // Nombre de faces du dé à lancer pour le sort
    public String getIndication() {return "";}          // Les indications du sort, s'il y a un dé à lancer

    public String lancerSort(Personnage personnage, Personnage personnageCible, int resultatJet) {
        return "";
    }
}
