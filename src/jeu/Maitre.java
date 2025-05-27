package jeu;

import jeu.entites.Obstacle;
import jeu.entites.equipements.Equipement;
import jeu.entites.personnages.*;
import jeu.entites.personnages.races.*;

import java.util.List;

public class Maitre {

    private Donjon _donjon;

    private List<Personnage> _persoInitiative;


    public void creerJoueur(String nom, int classe, int race, int force, int dexterite, int vitesse, int initiative) {
        Statistiques stats = new Statistiques(0, force, dexterite, vitesse, initiative);
        Race ra = new Race("Race inconnue",new Statistiques());

        switch (race) {
            case 1 -> ra = new Humain();
            case 2 -> ra = new Nain();
            case 3 -> ra = new Elfe();
            case 4 -> ra = new Halfelin();
        }
        switch (classe) {
            case 1 -> ListeEntites.ajouteJoueur(new Guerrier(nom,ra,stats));
            case 2 -> ListeEntites.ajouteJoueur(new Clerc(nom,ra,stats));
            case 3 -> ListeEntites.ajouteJoueur(new Magicien(nom,ra,stats));
            case 4 -> ListeEntites.ajouteJoueur(new Roublard(nom,ra,stats));
        }

    }

    public boolean caseOccupee(int x, int y) {
        return _donjon.caseOccupee(x,y);
    }

    public void creerMonstre(String nom, int degats, int portee, int pv, int force, int dexterite, int vitesse, int initiative) {
        ListeEntites.ajouteMonstre(new Monstre(nom, degats, portee, new Statistiques(pv, force, dexterite, vitesse, initiative)));
    }

    public void initialiseDonjon(String nom, int largeur, int hauteur) {
        if ((largeur >= 15 && hauteur >= 15) && (largeur <= 25 && hauteur <= 25)) {
            _donjon = new Donjon(nom, largeur, hauteur);
        }
    }


    public void placerJoueur(int indiceJoueur, int posX, int posY) {
        ListeEntites.getJoueur(indiceJoueur).setPosition(posX,posY);
        _donjon.ajouteJoueur(ListeEntites.getJoueur(indiceJoueur));
    }

    public void placerMonstre(int indiceMonstre, int numeroMonstre,int posX, int posY) {
        Monstre monstre = new Monstre(ListeEntites.getMonstre(indiceMonstre),numeroMonstre);
        monstre.setPosition(posX,posY);
        _donjon.ajouteMonstre(monstre);
    }

    public void placerEquipement(Equipement equipement, int posX, int posY) {
        equipement.setPosition(posX,posY);
        _donjon.ajouteEquipement(equipement);
    }

    public void placerObstacle(int posX, int posY) {
        _donjon.ajouteObstacle(new Obstacle(posX,posY));
    }

    public String afficherJoueur(int indice) {
        return ListeEntites.getJoueur(indice).afficherJoueur();
    }
    public String afficherMonstre(int indice) {
        return ListeEntites.getJoueur(indice).afficherJoueur();
    }


    public String afficheDonjon() {
        if (_donjon != null) {
            return _donjon.afficher();
        }
        return "Le donjon ne peut pas avoir ces dimensions.\nDimensions min : 15x15\nDimensions max : 25x25\n";
    }

}
