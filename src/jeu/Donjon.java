package jeu;

import jeu.entites.Entite;

import java.util.HashMap;

public class Donjon {
    private String _nom;
    private HashMap<Position, Entite> _carte;

    public Donjon(String nom) {
        _nom=nom;
    }
}
