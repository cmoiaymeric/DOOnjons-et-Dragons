package jeu;

import java.util.Random;

public class Donjon {
    private final int _largeur;
    private final int _hauteur;

    public Donjon() {
        Random rand = new Random();
        _largeur = rand.nextInt(15, 25);
        _hauteur = rand.nextInt(15, 25);
    }

    public void creerCarte() {
        // On affiche d'abord l'entête de la carte
        System.out.print("\t" + " "); // Espace pour les numéros de ligne
        for (int i = 0; i < _largeur; i++) {
            System.out.print((char) ('A' + i) + " ");
        }
        System.out.println();

        // On remplit la carte
        for (int i = 0; i < _hauteur; i++) {
            System.out.printf("%2d | ", i+1);
            for (int j = 0; j < _largeur; j++) {
                    System.out.print(". ");
            }
            System.out.println("|");
        }
    }
    public int getLargeur() {return _largeur;}

    public int getHauteur() {return _hauteur;}
}
