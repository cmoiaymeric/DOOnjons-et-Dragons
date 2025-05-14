package jeu;

import jeu.entites.Entite;

import java.util.HashMap;

public class Donjon {
    private String _nom;
    private int _largeur;
    private int _longueur;
    private HashMap<Position, Entite> _carte;

    public Donjon(String nom, int largeur, int longueur) {
        _nom=nom;
        _carte = new HashMap<Position, Entite>();
        _largeur=largeur;
        _longueur=longueur;
    }

    public String affiche() {
        String txt = "";
        for (int y=0; y<_longueur; y++) {
            for (int x=0; x<_largeur; x++) {
                if (_carte.containsKey(new Position(x,y))) {
                    txt+=_carte.get(new Position(x,y));
                } else {
                    txt+=" . ";
                }
            }
            txt+="\n";
        }
        return txt;
    }

    public void place(Entite entite, Position position) {
        _carte.put(position,entite);
    }


}
