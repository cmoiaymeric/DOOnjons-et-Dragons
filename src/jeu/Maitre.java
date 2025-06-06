package jeu;

import jeu.entites.Entite;
import jeu.entites.EnumEntites;
import jeu.entites.Obstacle;
import jeu.entites.equipements.EnumEquipements;
import jeu.entites.equipements.Equipement;
import jeu.entites.personnages.*;
import jeu.entites.personnages.races.*;

import java.util.*;

public class Maitre {
    private List<Joueur> _joueurs = new ArrayList<>();
    private List<Monstre> _monstres = new ArrayList<>();

    private Donjon _donjon;
    private Map<Personnage,Integer> _persoInitiative = new HashMap<>();     //besoin temporairement (définission de l'ordre)
    private List<Personnage> _ordrePersonnages = new ArrayList<>();

    public void ajouteJoueur(Joueur joueur) {
        _joueurs.add(joueur);
    }
    public void ajouteMonstre(Monstre monstre) { _monstres.add(monstre); }
    public Joueur getJoueur(int indice) {
        return _joueurs.get(indice);
    }
    public Monstre getMonstre(int indice) {
        return _monstres.get(indice);
    }
    public int getNombreJoueurs() {return _joueurs.size();}
    public int getNombreMonstres() {return _monstres.size();}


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
            case 1 -> ajouteJoueur(new Guerrier(nom,ra,stats));
            case 2 -> ajouteJoueur(new Clerc(nom,ra,stats));
            case 3 -> ajouteJoueur(new Magicien(nom,ra,stats));
            case 4 -> ajouteJoueur(new Roublard(nom,ra,stats));
        }

    }
    public void setJoueursPvMax() {
        for (int i=0; i<getNombreJoueurs(); i++) {
            getJoueur(i).setPv(getJoueur(i).getStats().getVie());
        }
    }

    public boolean caseOccupee(int x, int y) {
        return _donjon.caseOccupee(x,y);
    }
    public boolean caseBloquee(int x, int y) {
        return _donjon.caseBloquee(x,y);
    }
    public int nombreEntiteSurCase(EnumEntites type, int x, int y) {
        return _donjon.entitesSurCase(x,y,type).size();
    }

    public void creerMonstre(String nom, int numero, int degats, int portee, int armure, int pv, int force, int dexterite, int vitesse, int initiative) {
        ajouteMonstre(new Monstre(nom, numero, degats, portee, armure, new Statistiques(pv, force, dexterite, vitesse, initiative)));
    }
    public void reinitialiserMonstres() {
        _monstres = new ArrayList<>();
    }

    public void initialiseDonjon(String nom, int largeur, int hauteur) {
        if ((largeur >= 15 && hauteur >= 15) && (largeur <= 25 && hauteur <= 25)) {
            _donjon = new Donjon(nom, largeur, hauteur);
        }
    }
    public int getLargeurDonjon() {return _donjon.getLargeur();}
    public int getHauteurDonjon() {return _donjon.getHauteur();}


    public void placerJoueur(int indiceJoueur, int posX, int posY) {
        getJoueur(indiceJoueur).setPosition(posX,posY);
        _donjon.ajouteEntite(getJoueur(indiceJoueur));
    }

    public void placerMonstre(int indiceMonstre,int posX, int posY) {
        getMonstre(indiceMonstre).setPosition(posX,posY);
        _donjon.ajouteEntite(getMonstre(indiceMonstre));
    }

    public void placerEquipement(Equipement equipement, int posX, int posY) {
        equipement.setPosition(posX,posY);
        _donjon.ajouteEntite(equipement);
    }

    public void placerObstacle(int posX, int posY) {
        _donjon.ajouteEntite(new Obstacle(posX,posY));
    }

    public String afficherJoueur(int indice) {
        return getJoueur(indice).afficher();
    }
    public String afficherMonstre(int indice) {
        return getJoueur(indice).afficher();
    }


    public String afficheDonjon() {
        if (_donjon != null) {
            return _donjon.afficher();
        }
        return "Le donjon ne peut pas avoir ces dimensions.\nDimensions min : 15x15\nDimensions max : 25x25\n";
    }

    public void equipeJoueur(int indiceJoueur, int indiceEquipement) {
        getJoueur(indiceJoueur).equiperEquipement(indiceEquipement);
    }

    public void reinitialiserOrdre() {
        _ordrePersonnages = new ArrayList<>();
        _persoInitiative = new HashMap<>();
    }
    public void defInitiativePersonnage(Personnage personnage, int initiative) {
        int initiativeTotale = initiative + personnage.getStats().getInitiative();
        _persoInitiative.put(personnage, initiativeTotale);
        _ordrePersonnages.add(personnage);
        _ordrePersonnages.sort(Comparator.comparingInt(_persoInitiative::get).reversed());  //trie les persos dans _ordrePersonnages à l'aide du Hashmap<Perso,initiative>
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

    public int attaquePersonnage(int indiceAttaquant, Personnage cible, int degats) {
        int deg = getPersonnageParOrdre(indiceAttaquant).attaquer(cible,degats);
        if (cible.getPv() <= 0) {
            _donjon.retirerEntite(cible);
            cible.setPosition(-1,-1);
        }
        return deg;
    }

    public Personnage getPersonnageParPosition(Position position) {
        for (int i=0; i<getNombrePersonnages(); i++) {
            if (getPersonnageParOrdre(i).getPosition().equals(position)) {
                return getPersonnageParOrdre(i);
            }
        }
        return null;
    }

    public int nombreEquipementSurCase(int posX, int posY) {
        return _donjon.entitesSurCase(posX,posY,EnumEntites.EQUIPEMENT).size();
    }
    public Equipement getEquipementSurCase(int indice, int posX, int posY) {
        return (Equipement)_donjon.entitesSurCase(posX,posY,EnumEntites.EQUIPEMENT).get(indice);
    }
    public void ramasser(int indiceJoueur, Equipement equipement) {
        getJoueur(indiceJoueur).ajoutInventaire(equipement);
        _donjon.retirerEntite(equipement);
    }


    public Joueur unJoueurMort() {
        for (Joueur joueur : _joueurs) {
            if (joueur.getPv() == 0) {
                return joueur;
            }
        }
        return null;
    }

    public boolean tousMonstresMorts() {
        for (Monstre monstre : _monstres) {
            if (monstre.getPv() > 0) {
                return false;
            }
        }
        return true;
    }


    public void genererDonjonAuto(int seed) {
        if (seed==1) {
            initialiseDonjon("La crique", 20, 16);
            placerObstacle(10, 8);
            placerObstacle(10, 9);
            placerObstacle(11, 9);
            placerObstacle(11, 10);
            placerObstacle(11, 11);

            placerObstacle(7, 11);
            placerObstacle(7, 12);
            placerObstacle(6, 12);
            placerObstacle(5, 12);

            placerObstacle(16, 3);
            placerObstacle(16, 2);
            placerObstacle(17, 3);
            placerObstacle(17, 4);
            placerObstacle(17, 5);

            creerMonstre("Dragon", 1, 15, 8, 15, 25, 15, 15, 15, 12);
            creerMonstre("Squelette", 1, 4, 4, 5, 8, 0, 8, 8, 5);
            creerMonstre("Squelette", 2, 4, 4, 5, 8, 0, 8, 8, 5);

            for (int j = 0; j < getNombreJoueurs(); j++) {
                placerJoueur(j, 2, j * 2 + 2);
            }

            placerMonstre(0, 18, 14);
            placerMonstre(1, 16, 10);
            placerMonstre(2, 13, 13);

            placerEquipement(EnumEquipements.EPEE_DEUX_MAINS.getEquipement(), 10, 2);
            placerEquipement(EnumEquipements.ARBALETE_LEGERE.getEquipement(), 4, 14);
            placerEquipement(EnumEquipements.ARMURE_ECAILLES.getEquipement(), 7, 1);
        }
    }

}
