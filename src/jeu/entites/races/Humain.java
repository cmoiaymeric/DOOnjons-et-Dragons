package jeu.entites.races;

import jeu.entites.Statistiques;

public class Humain extends Race {
    public Humain() {
        super("humain", new Statistiques(2,2,2,2,2));
    }
}
