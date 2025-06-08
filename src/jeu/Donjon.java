package jeu;

import jeu.entites.Entite;
import jeu.entites.EnumEntites;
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

    private List<Entite> _entites;

    public Donjon(String nom, int largeur, int hauteur) {
        _nom=nom;
        _largeur=largeur;
        _hauteur=hauteur;
        _entites = new ArrayList<>();
    }

    public int getLargeur() {return _largeur;}
    public int getHauteur() {return _hauteur;}

    // Teste s'il y a une entité sur la case x;y
    public boolean caseOccupee(int x, int y) {
        return entitesSurCase(x,y).size() > 0;
    }

    // Renvoie une liste de toutes les entités sur la case x;y
    public List<Entite> entitesSurCase(int x, int y) {
        List<Entite> presents = new ArrayList<>();
        for (Entite entite : _entites) {
            if (entite.getX()==x && entite.getY()==y) {
                presents.add(entite);
            }
        }
        return presents;
    }
    // Renvoie une liste de des entités du type typeEntite sur la case x;y
    public List<Entite> entitesSurCase(int x, int y, EnumEntites typeEntite) {
        List<Entite> presents = new ArrayList<>();
        for (Entite entite : _entites) {
            if (entite.getX()==x && entite.getY()==y && entite.getTypeEntite() == typeEntite) {
                presents.add(entite);
            }
        }
        return presents;
    }
    // Teste si la case x;y est bloquée par une entité (equipements pas bloquants)
    public boolean caseBloquee(int x, int y) {
        for (Entite entite : entitesSurCase(x,y)) {
            if (entite.getTypeEntite() != EnumEntites.EQUIPEMENT) {
                return true;
            }
        }
        return false;
    }

    // Ajoute l'entite au donjon
    public void ajouteEntite(Entite entite) {
        _entites.add(entite);
    }

    public boolean retirerEntite(Entite entite) {
        for (Entite e : _entites) {
            if (entite == e) {
                _entites.remove(e);
                return true;
            }
        }
        return false;
    }

    // Renvoie un tableau [,] contentant les cases de la carte
    private String[][] creerCarte() {
        String[][] map = new String[_hauteur][_largeur];
        for (int y=0; y<_hauteur; y++) {
            for (int x=0; x<_largeur; x++) {
               map[y][x] = " . ";
            }
        }
        for (int i=_entites.size()-1; i>=0; i--) {
            Entite e = _entites.get(i);
            map[e.getY()-1][e.getX()-1] = e.getPseudo();
        }
        return map;
    }

    // Renvoie la carte du donjon avec les cases remplies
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
        sb.append(Couleur.bleu("Jou")+" : Joueur  |  "+Couleur.rouge("Mo1")+" : Monstre  |  "+Couleur.fondBlanc("   ")+" : Obstacle  | equ : Équipement");

        return sb.toString();
    }
}
