package jeu;

import jeu.entites.equipements.Equipement;
import jeu.entites.personnages.Joueur;
import jeu.entites.personnages.Monstre;

import java.util.ArrayList;
import java.util.List;

public class Maitre {
    private List<Joueur> _joueurs;
    private List<Monstre> _monstres;
    private List<Equipement> _equipements;
    private Donjon _donjon;

    public Maitre() {
        _joueurs = new ArrayList<Joueur>();
        _monstres = new ArrayList<Monstre>();
        _equipements = new ArrayList<Equipement>();
    }

    public void creerMonstre(String nom, int numero, Statistiques stats) {
        Monstre monstre = new Monstre(nom,numero,stats);
        _monstres.add(monstre);
    }

    public void initialiseDonjon(String nom, int largeur, int hauteur) {
        _donjon = new Donjon(nom, largeur, hauteur);
    }

}
