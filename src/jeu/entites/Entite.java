package jeu.entites;

import jeu.Statistiques;

public abstract class Entite {
    protected String _nom;

    public Entite(String nom) {
        _nom = nom;
    }

    public String getNom() {
        return _nom;
    }

}
