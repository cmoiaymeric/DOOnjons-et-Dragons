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

    private List<Entite> _joueurs;
    private List<Entite> _monstres;
    private List<Entite> _equipements;
    private List<Entite> _obstacles;

    private List<Entite> _entites;

    public Donjon(String nom, int largeur, int hauteur) {
        _nom=nom;
        _largeur=largeur;
        _hauteur=hauteur;
        _joueurs = new ArrayList<>();
        _monstres = new ArrayList<>();
        _equipements = new ArrayList<>();
        _obstacles = new ArrayList<>();
        _entites = new ArrayList<>();
    }

    public int getLargeur() {return _largeur;}
    public int getHauteur() {return _hauteur;}

    public boolean caseOccupee(int x, int y) {
        for (Entite obstacle : _obstacles) {
            if (obstacle.getX()==x && obstacle.getY()==y) {
                return true;
            }
        }
        return false;
    }

    private String[][] creerCarte() {
        String[][] map = new String[_hauteur][_largeur];
        for (int y=0; y<_hauteur; y++) {
            for (int x=0; x<_largeur; x++) {
               map[y][x] = " . ";
            }
        }
        _entites.addAll(_joueurs);
        _entites.addAll(_monstres);
        _entites.addAll(_equipements);
        _entites.addAll(_obstacles);
        for (Entite e : _entites) {
            map[e.getY()-1][e.getX()-1] = e.getPseudo();
        }
        return map;
    }

    public void ajouteJoueur(Joueur joueur) {
        _joueurs.add(joueur);
    }
    public void ajouteMonstre(Monstre monstre) {
        _monstres.add(monstre);
    }
    public void ajouteEquipement(Equipement equipement) {
        _equipements.add(equipement);
    }
    public void ajouteObstacle(Obstacle obstacle) {
        _obstacles.add(obstacle);
    }

    public String afficher() {
        StringBuilder sb = new StringBuilder();
        String[][] carte = creerCarte();

        sb.append("\t\t Vous êtes dans le donjon : ");
        sb.append(this._nom);
        sb.append("\n\n");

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
                sb.append(carte[y][x]);
            }
            sb.append(" | \n");
        }

        sb.append("   *");
        sb.append("-".repeat(Math.max(0, (_largeur * 3) + 2)));
        sb.append("*\n");

        return sb.toString();
    }
}
