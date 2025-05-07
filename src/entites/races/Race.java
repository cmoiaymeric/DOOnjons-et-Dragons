package entites.races;

import entites.Statistiques;

import java.util.ArrayList;

public abstract class Race {
    private String _nom;
    private Statistiques _bonus;

    public Race(String nom, Statistiques bonus) {
        _nom = nom;
        _bonus = bonus;
    }
}
