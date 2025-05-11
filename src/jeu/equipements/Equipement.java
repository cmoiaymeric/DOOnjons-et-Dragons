package jeu.equipements;

public abstract class Equipement {
    protected String _nom;

    public Equipement(String nom) {
        this._nom = nom;
    }

    public String getNom() {
        return _nom;
    }
}
