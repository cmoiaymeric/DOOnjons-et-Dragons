package jeu.entites.equipements;
import jeu.De;
import jeu.Statistiques;

public class Arme extends Equipement {
    protected int _facesDe;
    protected int _nombreDe;
    protected int _portee;

    public Arme(String nom, int facesDe, int nombreDe, int portee, Statistiques bonus) {
        super(nom, TypesEquipement.ARME, bonus);
        _facesDe = facesDe;
        _nombreDe = nombreDe;
        _portee = portee;
    }

    public int getFacesDe() {
        return _facesDe;
    }   // Renvoie le nombre de faces du dé pour les jets de dégats
    public int getNombreDe() {      // Renvoie le nombre de dé pour les jets de dégats
        return _nombreDe;
    }

    public int getPortee() {
        return _portee;
    }
}
