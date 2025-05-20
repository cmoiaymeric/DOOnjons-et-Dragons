package jeu;

import jeu.entites.Entite;
import jeu.entites.Obstacle;
import jeu.entites.equipements.Equipement;
import jeu.entites.personnages.*;
import jeu.entites.personnages.races.*;

import java.util.ArrayList;
import java.util.List;

public class Maitre {
    private Donjon _donjon;

    private List<Joueur> _joueurs = new ArrayList<Joueur>();
    private List<Monstre> _monstres = new ArrayList<Monstre>();

    public Maitre() {
    }

    public void creerJoueur(String nom, EnumClasses classe, EnumRaces race, int force, int dexterite, int vitesse, int initiative) {
        Statistiques stats = new Statistiques(0, force, dexterite, vitesse, initiative);
        Race ra = new Race("race inconnue",new Statistiques());
        switch (race) {
            case HUMAIN -> ra = new Humain();
            case NAIN -> ra = new Nain();
            case ELFE -> ra = new Elfe();
            case HALFELIN -> ra = new Halfelin();
        }
        switch (classe) {
            case GUERRIER -> _joueurs.add(new Guerrier(nom,ra,stats));
            case CLERC -> _joueurs.add(new Clerc(nom,ra,stats));
            case MAGICIEN -> _joueurs.add(new Magicien(nom,ra,stats));
            case ROUBLARD -> _joueurs.add(new Roublard(nom,ra,stats));
        }

    }
    public void creerMonstre(String nom, int pv, int force, int dexterite, int vitesse, int initiative) {
        _monstres.add(new Monstre(nom,1,new Statistiques(pv, force, dexterite, vitesse, initiative)));
    }

    public void initialiseDonjon(String nom, int largeur, int hauteur) {
        if ((largeur >= 15 && hauteur >= 15) && (largeur <= 25 && hauteur <= 25)) {
            _donjon = new Donjon(nom, largeur, hauteur);
        }
    }


    public void placeJoueur(int indicePersonnage, int posX, int posY) {
        _joueurs.get(indicePersonnage).setPosition(posX,posY);
        _donjon.ajouteJoueur(_joueurs.get(indicePersonnage));
    }
    public void placeMonstre(int indiceMonstre, int posX, int posY) {
        _monstres.get(indiceMonstre).setPosition(posX,posY);
        _donjon.ajouteMonstre(_monstres.get(indiceMonstre));
    }


    public void placeEquipement(Equipement equipement, int posX, int posY) {
        equipement.setPosition(posX,posY);
        _donjon.ajouteEquipement(equipement);
    }

    public void placeObstacle(int posX, int posY) {
        _donjon.ajouteObstacle(new Obstacle(posX,posY));
    }


    public String afficheDonjon() {
        if (_donjon != null) {
            return _donjon.affiche();
        }
        return "Le donjon ne peut pas avoir ces dimensions.\nDimensions min : 15x15\nDimensions max : 25x25\n";
    }

}
