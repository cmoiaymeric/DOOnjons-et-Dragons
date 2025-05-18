package jeu;

import jeu.entites.Entite;
import jeu.entites.Obstacle;
import jeu.entites.equipements.Equipement;
import jeu.entites.personnages.Joueur;
import jeu.entites.personnages.Monstre;
import jeu.entites.personnages.Personnage;

import java.util.ArrayList;
import java.util.List;

public class Maitre {
    private Donjon _donjon;

    private List<Personnage> _personnages;

    public Maitre() {
        _donjon = new Donjon("Le donjon",25,25);
    }

    public void initialiseDonjon(String nom, int largeur, int hauteur) {
        _donjon = new Donjon(nom, largeur, hauteur);
    }


    public void placeJoueur(Joueur joueur, int posX, int posY) {
        joueur.setPosition(posX,posY);
        _donjon.ajouteJoueur(joueur);
    }

    public void placeMonstre(Monstre monstre, int posX, int posY) {
        monstre.setPosition(posX,posY);
        _donjon.ajouteMonstre(monstre);
    }

    public void placeEquipement(Equipement equipement, int posX, int posY) {
        equipement.setPosition(posX,posY);
        _donjon.ajouteEquipement(equipement);
    }

    public void placeObstacle(int posX, int posY) {
        _donjon.ajouteObstacle(new Obstacle(posX,posY));
    }


    public String afficheDonjon() {
        return _donjon.affiche();
    }

}
