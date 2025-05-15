package jeu;

import jeu.entites.Entite;
import jeu.entites.Obstacle;
import jeu.entites.equipements.Equipement;
import jeu.entites.personnages.Joueur;
import jeu.entites.personnages.Monstre;

import java.util.ArrayList;
import java.util.List;

public class Donjon {
    private String _nom;
    private int _largeur;
    private int _hauteur;
    private String[][] _carte;

    public Donjon(String nom, int largeur, int hauteur) {
        _nom=nom;
        _largeur=largeur;
        _hauteur=hauteur;
        _carte = creerCarte();
    }

    private String[][] creerCarte() {
        String[][] map = new String[_hauteur][_largeur];
        for (int y=0; y<_hauteur; y++) {
            for (int x=0; x<_largeur; x++) {
               map[y][x] = " . ";
            }
        }
        return map;
    }

    public void ajouteEntites(List<Entite> entites){
        for(int i = 0; i < entites.size(); i++){
            int y = entites.get(i).getY();
            int x = entites.get(i).getX();
            _carte[y-1][x-1] = entites.get(i).getPseudo();
        }
    }

    public String affiche() {

        StringBuilder sb = new StringBuilder();

        // On affiche d'abord l'entête de la carte
        sb.append("\t" + " "); // Espace pour les numéros de ligne
        for (int i = 0; i < _largeur; i++) {
            sb.append(String.format(" " + (char) ('A' + i) + " "));
        }
        sb.append("\n");

        sb.append("   *");
        sb.append("-".repeat(Math.max(0, (_largeur * 3) + 2)));
        sb.append("*\n");

        for (int y = 0; y < _hauteur; y++) {
            sb.append(String.format("%2d | ", y + 1)); // Affiche le numéro de ligne
            for (int x = 0; x < _largeur; x++) {
                sb.append(_carte[y][x]);
            }
            sb.append(" | \n");
        }

        sb.append("   *");
        sb.append("-".repeat(Math.max(0, (_largeur * 3) + 2)));
        sb.append("*\n");

        return sb.toString();
    }
}
