package jeu.entites.personnages.races;

import jeu.Statistiques;

public class Race {
    protected String _nom;
    protected Statistiques _bonus;

    public Race(String nom, Statistiques bonus) {
        _nom = nom;
        _bonus = bonus;
    }

    public String getNom() {return _nom;}

    //Revoie les statistiques bonus de la race
    public Statistiques getStats() {
        return _bonus;
    }
}
