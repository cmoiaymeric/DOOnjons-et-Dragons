package jeu.entites.personnages;

import jeu.Statistiques;
import jeu.entites.personnages.Personnage;

public class Monstre extends Personnage {
    private int _nombre;

    public Monstre(String nom, int nombre, Statistiques statsMax) {
        super(nom, statsMax);
        _nombre = nombre;
    }
}
