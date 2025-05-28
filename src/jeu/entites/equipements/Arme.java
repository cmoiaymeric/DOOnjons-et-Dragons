package jeu.entites.equipements;
import jeu.De;
import jeu.Statistiques;

public class Arme extends Equipement {
    protected int _facesDe;
    protected int _nombreDe;
    protected int _portee;
    protected Statistiques _bonus;

    public Arme(String nom, int facesDe, int nombreDe, int portee, Statistiques bonus) {
        super(nom, TypesEquipement.ARME);
        _facesDe = facesDe;
        _nombreDe = nombreDe;
        _portee = portee;
        _bonus = bonus;
    }

    public Statistiques getBonus() {
        return _bonus;
    }

    public int getDegats() {
        return De.lancer(_facesDe,_nombreDe);
    }

    public int getPortee() {
        return _portee;
    }
}
