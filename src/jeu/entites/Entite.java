package jeu.entites;

import jeu.Statistiques;
import jeu.Position;

public abstract class Entite {
    protected String _nom;
    protected Statistiques _stats;
    protected int _pv;
    protected Position _position;

    public Entite(String nom, Statistiques stats) {
        _nom = nom;
        _stats = stats;
        _pv = _stats.getVie();
        _position= new Position();
    }

    public void setPosition(int x, int y) {
        _position = new Position(x,y);
    }
}
