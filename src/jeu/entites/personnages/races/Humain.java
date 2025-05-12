package jeu.entites.personnages.races;

import jeu.Statistiques;

public class Humain extends Race {
    public Humain() {
        super("Humain", new Statistiques(2,2,2,2,2));
    }
}
