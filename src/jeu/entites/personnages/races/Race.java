package jeu.entites.personnages.races;

import jeu.Statistiques;

public abstract class Race {
    protected String _nom;
    protected Statistiques _bonus;

    public Race(String nom, Statistiques bonus) {
        _nom = nom;
        _bonus = bonus;
    }

    public String getNom() {return _nom;}
    public Statistiques getStats() {
        return _bonus;
    }
}
