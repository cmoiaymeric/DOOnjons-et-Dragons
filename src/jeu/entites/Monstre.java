package jeu.entites;

public class Monstre extends Entite {
    private int _nombre;

    public Monstre(String nom, int nombre, Statistiques statsMax) {
        super(nom, statsMax);
        _nombre = nombre;
    }
}
