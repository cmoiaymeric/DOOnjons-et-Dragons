package jeu.entites.personnages;

import jeu.Statistiques;
import jeu.entites.Entite;

public abstract class Personnage extends Entite {
    protected String _nom;
    protected Statistiques _stats;
    protected int _pv;

    public Personnage(String nom, Statistiques stats) {
        super(nom);
        _stats = stats;
        _pv = _stats.getVie();
    }

    public int getPv() {
        return _pv;
    }
    public void setPv(int pv) {
        _pv = pv;
    }

    public Statistiques getStats() {
        return _stats;
    }
}
