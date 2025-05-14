package jeu.entites.equipements;
import jeu.De;
import jeu.Statistiques;

public class Arme extends Equipement {
    protected De _degats;
    protected int _portee;
    protected Statistiques _bonus;

    public Arme(String nom, De degats, int portee, Statistiques bonus) {
        super(nom);
        _degats = degats;
        _portee = portee;
        _bonus = bonus;
    }

    public Statistiques getBonus() {
        return _bonus;
    }

    public int getDegats() {
        return _degats.lancer();
    }

    public int getPortee() {
        return _portee;
    }
}
