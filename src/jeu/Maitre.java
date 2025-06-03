package jeu;

import jeu.entites.EnumEntites;
import jeu.entites.Obstacle;
import jeu.entites.equipements.Equipement;
import jeu.entites.personnages.*;
import jeu.entites.personnages.races.*;

import java.util.*;

public class Maitre {

    private Donjon _donjon;
    private Map<Personnage,Integer> _persoInitiative = new HashMap<>();
    private List<Personnage> _ordrePersonnages = new ArrayList<>();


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

    public void creerMonstre(String nom, int numero, int degats, int portee, int armure, int pv, int force, int dexterite, int vitesse, int initiative) {
        ListeEntites.ajouteMonstre(new Monstre(nom, numero, degats, portee, armure, new Statistiques(pv, force, dexterite, vitesse, initiative)));
    }

    public void initialiseDonjon(String nom, int largeur, int hauteur) {
        if ((largeur >= 15 && hauteur >= 15) && (largeur <= 25 && hauteur <= 25)) {
            _donjon = new Donjon(nom, largeur, hauteur);
        }
    }


    public void placerJoueur(int indiceJoueur, int posX, int posY) {
        ListeEntites.getJoueur(indiceJoueur).setPosition(posX,posY);
        _donjon.ajouteEntite(ListeEntites.getJoueur(indiceJoueur));
    }

    public void placerMonstre(int indiceMonstre,int posX, int posY) {
        ListeEntites.getMonstre(indiceMonstre).setPosition(posX,posY);
        _donjon.ajouteEntite(ListeEntites.getMonstre(indiceMonstre));
    }

    public void placerEquipement(Equipement equipement, int posX, int posY) {
        equipement.setPosition(posX,posY);
        _donjon.ajouteEntite(equipement);
    }

    public void placerObstacle(int posX, int posY) {
        _donjon.ajouteEntite(new Obstacle(posX,posY));
    }

    public String afficherJoueur(int indice) {
        return ListeEntites.getJoueur(indice).afficher();
    }
    public String afficherMonstre(int indice) {
        return ListeEntites.getJoueur(indice).afficher();
    }


    public String afficheDonjon() {
        if (_donjon != null) {
            return _donjon.afficher();
        }
        return "Le donjon ne peut pas avoir ces dimensions.\nDimensions min : 15x15\nDimensions max : 25x25\n";
    }

    public void equipeJoueur(int indiceJoueur, int indiceEquipement) {
        ListeEntites.getJoueur(indiceJoueur).equiperEquipement(indiceEquipement);
    }

    public void defInitiativePersonnage(Personnage personnage, int initiative) {
        int initiativeTotale = initiative + personnage.getStats().getInitiative();
        _persoInitiative.put(personnage, initiativeTotale);
        _ordrePersonnages.add(personnage);
        _ordrePersonnages.sort(Comparator.comparingInt(_persoInitiative::get).reversed());
    }
    public int getNombrePersonnages() {
        return _ordrePersonnages.size();
    }
    public Personnage getPersonnageParOrdre(int indice) {
        return _ordrePersonnages.get(indice);
    }


    public boolean deplacerPersonnage(int indicePersonnage, int posX, int posY) {
        return getPersonnageParOrdre(indicePersonnage).seDeplacer(posX, posY);
    }

    public Personnage getPersonnageParPosition(Position position) {
        for (int i=0; i<getNombrePersonnages(); i++) {
            if (getPersonnageParOrdre(i).getPosition().distanceEntre(position) == 0 && getPersonnageParOrdre(i).getTypeEntite() == EnumEntites.MONSTRE) {
                return getPersonnageParOrdre(i);
            }
        }
        return null;
    }

    public void ramasser(int indiceJoueur) {

    }

}
