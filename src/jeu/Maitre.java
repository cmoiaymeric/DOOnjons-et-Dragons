package jeu;

import jeu.entites.Entite;
import jeu.entites.Obstacle;
import jeu.entites.equipements.Equipement;
import jeu.entites.personnages.Joueur;
import jeu.entites.personnages.Monstre;

import java.util.ArrayList;
import java.util.List;

public class Maitre {
    private List<Entite> _joueurs;
    private List<Entite> _monstres;
    private List<Entite> _equipements;
    private List<Entite> _obstacles;
    private Donjon _donjon;

    public Maitre() {
        _joueurs = new ArrayList<>();
        _monstres = new ArrayList<>();
        _equipements = new ArrayList<>();
        _obstacles = new ArrayList<>();
    }

    public void creerMonstre(String nom, int numero, Statistiques stats) {
        Monstre monstre = new Monstre(nom,numero,stats);
        _monstres.add(monstre);
    }

    public void creerObstacle(int posX, int posY) {
        _obstacles.add(new Obstacle(posX,posY));
    }

    public void initialiseDonjon(String nom, int largeur, int hauteur) {
        _donjon = new Donjon(nom, largeur, hauteur);
    }

    public void ajouteEntitesDonjon() {
        List<Entite> L = new ArrayList<>(_joueurs);
        L.addAll(_monstres);
        L.addAll(_equipements);
        L.addAll(_obstacles);
        _donjon.ajouteEntites(L);
    }

    public String afficheDonjon() {
        return _donjon.affiche();
    }

}
