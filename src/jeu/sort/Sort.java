package jeu.sort;

import jeu.entites.personnages.Personnage;

public abstract class Sort {

    protected String _nom;
    protected Integer _facesDe;

    public Sort(String nom, Integer facesDe){
        this._nom = nom;
        this._facesDe = facesDe;
    }

    public String getNom() {return _nom;}
    public Integer getFacesDe() {return _facesDe;}
    public String getIndication() {return "";}

    public String lancerSort(Personnage personnage, Personnage personnageCible, int resultatJet) {
        return "";
    }
}
