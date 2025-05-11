package jeu.equipements;
import jeu.De;
import jeu.entites.Statistiques;

public abstract class Arme extends Equipement {
    protected De _degats;
    protected int _portee;
    protected Statistiques _bonus;

    public Arme(String nom, De degats, int portee, Statistiques bonus) {
        super(nom);
        _degats = degats;
        _portee = portee;
        _bonus = bonus;

    }
}
