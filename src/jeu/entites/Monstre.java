package jeu.entites;

import jeu.Statistiques;

public class Monstre extends Entite {
    private int _nombre;

    public Monstre(String nom, int nombre, Statistiques statsMax) {
        super(nom, statsMax);
        _nombre = nombre;
    }
}
