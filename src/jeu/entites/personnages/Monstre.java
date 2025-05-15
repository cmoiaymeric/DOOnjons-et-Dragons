package jeu.entites.personnages;

import jeu.Statistiques;
import jeu.entites.personnages.Personnage;

public class Monstre extends Personnage {
    private int _numero;

    public Monstre(String nom, int numero, Statistiques statsMax) {
        super(nom, statsMax);
        _numero = numero;
    }
}
