package jeu.entites.personnages;

import jeu.Statistiques;

public abstract class Personnage {
    protected String _nom;
    protected Statistiques _stats;
    protected int _pv;

    public Personnage(String nom, Statistiques stats) {
        _nom = nom;
        _stats = stats;
        _pv = _stats.getVie();
    }

}
