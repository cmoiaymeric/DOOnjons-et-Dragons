package jeu.entites;

import jeu.Statistiques;

public abstract class Entite {
    protected String _nom;
    protected Statistiques _stats;
    protected int _pv;

    public Entite(String nom, Statistiques stats) {
        _nom = nom;
        _stats = stats;
        _pv = _stats.getVie();
    }

}
