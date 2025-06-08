package jeu;

import jeu.entites.Entite;
import jeu.entites.EnumEntites;
import jeu.entites.Obstacle;
import jeu.entites.equipements.EnumEquipements;
import jeu.entites.equipements.Equipement;
import jeu.entites.personnages.*;
import jeu.entites.personnages.races.*;
import java.util.Random;

import java.util.*;

public class Maitre {
    private List<Joueur> _joueurs = new ArrayList<>();
    private List<Monstre> _monstres = new ArrayList<>();

    private Donjon _donjon;
    private Map<Personnage,Integer> _persoInitiative = new HashMap<>();     //besoin temporairement (définition de l'ordre)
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
    // Met tous les joueurs à leurs points de vie maximum
    public void setJoueursPvMax() {
        for (int i=0; i<getNombreJoueurs(); i++) {
            getJoueur(i).setPv(getJoueur(i).getStats().getVie());
        }
    }

    // Renvoie true s'il y a une entité sur la case
    public boolean caseOccupee(int x, int y) {
        return _donjon.caseOccupee(x,y);
    }
    // Renvoie true s'il y a une entité bloquante sur la case (équipements pas bloquants)
    public boolean caseBloquee(int x, int y) {
        return _donjon.caseBloquee(x,y);
    }
    // Renvoie le nombre d'entité du type spécifié sur la case x;y
    public int nombreEntiteSurCase(EnumEntites type, int x, int y) {
        return _donjon.entitesSurCase(x,y,type).size();
    }

    public void creerMonstre(String nom, int numero, int degats, int portee, int armure, int pv, int force, int dexterite, int vitesse, int initiative) {
        ajouteMonstre(new Monstre(nom, numero, degats, portee, armure, new Statistiques(pv, force, dexterite, vitesse, initiative)));
    }
    // Supprime tous les monstres qui ont été créés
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


    // Place des entités dans le donjon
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
        return getMonstre(indice).afficher();
    }


    // Renvoie la carte du donjon (pour affichage)
    public String afficheDonjon() {
        if (_donjon != null) {
            return _donjon.afficher();
        }
        return "Le donjon ne peut pas avoir ces dimensions.\nDimensions min : 15x15\nDimensions max : 25x25\n";
    }

    // Equipe le joueur à l'indiceJoueur avec l'équipement à l'indiceEquipement
    public void equipeJoueur(int indiceJoueur, int indiceEquipement) {
        getJoueur(indiceJoueur).equiperEquipement(indiceEquipement);
    }

    // Réinititalise l'ordre de jeu des personnages (pour un nouveau donjon)
    public void reinitialiserOrdre() {
        _ordrePersonnages = new ArrayList<>();
        _persoInitiative = new HashMap<>();
    }
    // Définit l'initiative totale du personnage et trie automatiquement dans _ordrePersonnage. initiative est le résultat au jet de dés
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
    // Ajoute l'équipement à l'inventaire du joueur, et l'enlève du donjon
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


    // Génération automatique d'un donjon, selon une seed. Si elle est supérieure ou égale à 10, le donjon est généré aléatoirement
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
        else if(seed == 2){
            initialiseDonjon("La caverne", 16, 18);

            placerObstacle(7, 13);
            placerObstacle(5, 14);
            placerObstacle(6, 7);
            placerObstacle(14, 5);
            placerObstacle(10, 9);
            placerObstacle(6, 11);
            placerObstacle(1, 14);
            placerObstacle(13, 6);
            placerObstacle(12, 17);
            placerObstacle(1, 6);
            placerObstacle(8, 6);
            placerObstacle(12, 14);
            placerObstacle(8, 7);
            placerObstacle(5, 14);
            placerObstacle(13, 13);

            creerMonstre("Liche", 1, 4, 8, 6, 18, 15, 5, 15, 1);
            creerMonstre("Liche", 2, 12, 17, 11, 14, 18, 10, 19, 12);
            creerMonstre("Démon", 3, 14, 1, 17, 20, 18, 11, 1, 9);

            for (int j = 0; j < getNombreJoueurs(); j++) {
                placerJoueur(j, 2, j * 2 + 2);
            }

            placerMonstre(0, 1, 11);
            placerMonstre(1, 1, 1);
            placerMonstre(2, 10, 15);

            placerEquipement(EnumEquipements.ARBALETE_LEGERE.getEquipement(), 12, 12);
            placerEquipement(EnumEquipements.MASSE_ARME.getEquipement(), 2, 12);
            placerEquipement(EnumEquipements.ARBALETE_LEGERE.getEquipement(), 5, 12);
            placerEquipement(EnumEquipements.RAPIERE.getEquipement(), 14, 15);
        }
        else if(seed == 3){
            initialiseDonjon("Les catacombes", 21, 21);
            placerObstacle(11, 16);
            placerObstacle(20, 17);
            placerObstacle(3, 4);
            placerObstacle(5, 1);
            placerObstacle(8, 8);
            placerObstacle(16, 7);
            placerObstacle(11, 8);
            placerObstacle(6, 10);
            placerObstacle(15, 11);
            placerObstacle(12, 18);
            placerObstacle(8, 16);
            placerObstacle(8, 4);
            placerObstacle(14, 9);
            placerObstacle(20, 11);
            placerObstacle(15, 4);
            creerMonstre("Dragon", 1, 7, 16, 18, 6, 14, 20, 9, 4);
            creerMonstre("Zombie", 2, 15, 16, 7, 12, 8, 19, 1, 12);
            creerMonstre("Spectre", 3, 17, 8, 4, 11, 2, 12, 1, 15);
            for (int j = 0; j < getNombreJoueurs(); j++) {
                placerJoueur(j, 2, j * 2 + 2);
            }
            placerMonstre(0, 18, 13);
            placerMonstre(1, 6, 2);
            placerMonstre(2, 3, 12);
            placerEquipement(EnumEquipements.EPEE_LONGUE.getEquipement(), 14, 14);
            placerEquipement(EnumEquipements.RAPIERE.getEquipement(), 8, 1);
            placerEquipement(EnumEquipements.ARMURE_ECAILLES.getEquipement(), 16, 12);
            placerEquipement(EnumEquipements.ARBALETE_LEGERE.getEquipement(), 1, 15);
        }
        else if(seed == 4) {
            initialiseDonjon("La forteresse oubliée", 25, 16);
            placerObstacle(5, 4);
            placerObstacle(14, 1);
            placerObstacle(6, 12);
            placerObstacle(16, 10);
            placerObstacle(6, 14);
            placerObstacle(6, 5);
            placerObstacle(10, 11);
            placerObstacle(6, 0);
            placerObstacle(18, 14);
            placerObstacle(16, 13);
            placerObstacle(10, 9);
            placerObstacle(10, 15);
            placerObstacle(9, 9);
            placerObstacle(11, 11);
            placerObstacle(3, 12);
            creerMonstre("Liche", 1, 11, 10, 16, 11, 19, 7, 12, 13);
            creerMonstre("Démon", 2, 15, 9, 13, 16, 17, 4, 14, 8);
            creerMonstre("Orc", 3, 15, 4, 1, 8, 2, 15, 7, 6);
            for (int j = 0; j < getNombreJoueurs(); j++) {
                placerJoueur(j, 2, j * 2 + 2);
            }
            placerMonstre(0, 20, 7);
            placerMonstre(1, 7, 10);
            placerMonstre(2, 14, 14);
            placerEquipement(EnumEquipements.EPEE_DEUX_MAINS.getEquipement(), 14, 10);
            placerEquipement(EnumEquipements.ARBALETE_LEGERE.getEquipement(), 6, 7);
            placerEquipement(EnumEquipements.EPEE_DEUX_MAINS.getEquipement(), 23, 3);
        }
        else if (seed == 5){
            initialiseDonjon("Le labyrinthe de feu", 15, 25);
            placerObstacle(11, 4);
            placerObstacle(7, 16);
            placerObstacle(12, 15);
            placerObstacle(4, 4);
            placerObstacle(11, 8);
            placerObstacle(8, 9);
            placerObstacle(14, 20);
            placerObstacle(13, 12);
            placerObstacle(9, 24);
            placerObstacle(7, 1);
            placerObstacle(12, 14);
            placerObstacle(11, 15);
            placerObstacle(7, 1);
            placerObstacle(7, 23);
            placerObstacle(8, 21);
            creerMonstre("Démon", 1, 16, 7, 11, 3, 19, 19, 1, 12);
            creerMonstre("Golem", 2, 11, 9, 4, 11, 14, 10, 16, 16);
            creerMonstre("Liche", 3, 18, 10, 13, 15, 17, 4, 13, 13);
            for (int j = 0; j < getNombreJoueurs(); j++) {
                placerJoueur(j, 2, j * 2 + 2);
            }
            placerMonstre(0, 1, 3);
            placerMonstre(1, 4, 22);
            placerMonstre(2, 13, 13);
            placerEquipement(EnumEquipements.EPEE_DEUX_MAINS.getEquipement(), 11, 22);
            placerEquipement(EnumEquipements.ARBALETE_LEGERE.getEquipement(), 12, 14);
            placerEquipement(EnumEquipements.ARC_COURT.getEquipement(), 1, 11);
        }
        else if (seed == 6) {
            initialiseDonjon("La tour brisée", 20, 17);
            placerObstacle(3, 14);
            placerObstacle(17, 13);
            placerObstacle(15, 3);
            placerObstacle(1, 1);
            placerObstacle(5, 14);
            placerObstacle(10, 10);
            placerObstacle(7, 16);
            placerObstacle(11, 7);
            placerObstacle(1, 15);
            placerObstacle(1, 9);
            placerObstacle(17, 9);
            placerObstacle(8, 4);
            placerObstacle(15, 3);
            placerObstacle(7, 11);
            placerObstacle(9, 11);
            creerMonstre("Golem", 1, 15, 19, 15, 3, 9, 13, 17, 3);
            creerMonstre("Zombie", 2, 3, 14, 8, 2, 15, 18, 14, 13);
            creerMonstre("Chimère", 3, 1, 11, 18, 4, 8, 20, 10, 17);
            for (int j = 0; j < getNombreJoueurs(); j++) {
                placerJoueur(j, 2, j * 2 + 2);
            }
            placerMonstre(0, 6, 2);
            placerMonstre(1, 2, 13);
            placerMonstre(2, 10, 16);
            placerEquipement(EnumEquipements.EPEE_DEUX_MAINS.getEquipement(), 8, 5);
            placerEquipement(EnumEquipements.MASSE_ARME.getEquipement(), 5, 10);
            placerEquipement(EnumEquipements.ARBALETE_LEGERE.getEquipement(), 1, 15);
            placerEquipement(EnumEquipements.ARMURE_ECAILLES.getEquipement(), 14, 1);
            placerEquipement(EnumEquipements.ARC_COURT.getEquipement(), 17, 16);
        }
        else if (seed == 7){
            initialiseDonjon("La caverne hurlante", 15, 18);
            placerObstacle(13, 14);
            placerObstacle(2, 9);
            placerObstacle(13, 11);
            placerObstacle(6, 8);
            placerObstacle(8, 6);
            placerObstacle(6, 12);
            placerObstacle(9, 5);
            placerObstacle(4, 5);
            placerObstacle(3, 12);
            placerObstacle(12, 8);
            placerObstacle(1, 6);
            placerObstacle(6, 6);
            placerObstacle(1, 12);
            placerObstacle(5, 4);
            placerObstacle(13, 9);
            creerMonstre("Dragon", 1, 10, 1, 7, 20, 15, 2, 10, 1);
            creerMonstre("Zombie", 2, 7, 9, 6, 12, 2, 17, 15, 16);
            creerMonstre("Démon", 3, 11, 9, 20, 12, 5, 18, 16, 6);
            for (int j = 0; j < getNombreJoueurs(); j++) {
                placerJoueur(j, 2, j * 2 + 2);
            }
            placerMonstre(0, 14, 17);
            placerMonstre(1, 6, 2);
            placerMonstre(2, 12, 15);
            placerEquipement(EnumEquipements.ARBALETE_LEGERE.getEquipement(), 10, 10);
            placerEquipement(EnumEquipements.ARMURE_ECAILLES.getEquipement(), 0, 13);
            placerEquipement(EnumEquipements.FRONDE.getEquipement(), 10, 6);
        }
        else if (seed == 8){
            initialiseDonjon("Le sanctuaire maudit", 16, 16);
            placerObstacle(7, 14);
            placerObstacle(14, 7);
            placerObstacle(7, 4);
            placerObstacle(10, 6);
            placerObstacle(5, 1);
            placerObstacle(12, 3);
            placerObstacle(11, 13);
            placerObstacle(3, 3);
            placerObstacle(15, 13);
            placerObstacle(5, 7);
            placerObstacle(1, 7);
            placerObstacle(9, 6);
            placerObstacle(10, 8);
            placerObstacle(3, 14);
            placerObstacle(13, 7);
            creerMonstre("Dragon", 1, 8, 11, 6, 18, 10, 3, 10, 12);
            creerMonstre("Gobelin", 2, 15, 3, 18, 13, 6, 12, 5, 2);
            creerMonstre("Gobelin", 3, 12, 8, 8, 4, 18, 8, 11, 4);
            for (int j = 0; j < getNombreJoueurs(); j++) {
                placerJoueur(j, 2, j * 2 + 2);
            }
            placerMonstre(0, 1, 4);
            placerMonstre(1, 9, 13);
            placerMonstre(2, 14, 9);
            placerEquipement(EnumEquipements.RAPIERE.getEquipement(), 6, 15);
            placerEquipement(EnumEquipements.ARBALETE_LEGERE.getEquipement(), 1, 6);
            placerEquipement(EnumEquipements.EPEE_DEUX_MAINS.getEquipement(), 14, 6);
            placerEquipement(EnumEquipements.FRONDE.getEquipement(), 2, 13);
        }
        else if (seed == 9){
            initialiseDonjon("Les ruines englouties", 15, 24);
            placerObstacle(6, 2);
            placerObstacle(7, 23);
            placerObstacle(1, 11);
            placerObstacle(8, 16);
            placerObstacle(1, 18);
            placerObstacle(1, 11);
            placerObstacle(8, 13);
            placerObstacle(8, 9);
            placerObstacle(3, 22);
            placerObstacle(1, 16);
            placerObstacle(10, 22);
            placerObstacle(4, 18);
            placerObstacle(6, 22);
            placerObstacle(14, 7);
            placerObstacle(2, 14);
            creerMonstre("Sirene", 1, 20, 10, 10, 14, 9, 1, 1, 14);
            creerMonstre("Dragon Marin", 2, 18, 8, 13, 10, 9, 13, 19, 12);
            creerMonstre("Poisson énervé", 3, 3, 13, 3, 13, 3, 12, 8, 16);
            for (int j = 0; j < getNombreJoueurs(); j++) {
                placerJoueur(j, 2, j * 2 + 2);
            }
            placerMonstre(0, 1, 14);
            placerMonstre(1, 7, 22);
            placerMonstre(2, 14, 16);
            placerEquipement(EnumEquipements.ARC_COURT.getEquipement(), 11, 14);
            placerEquipement(EnumEquipements.EPEE_LONGUE.getEquipement(), 8, 1);
            placerEquipement(EnumEquipements.EPEE_DEUX_MAINS.getEquipement(), 14, 19);
        }
        // Le reste est aléatoire
        else if (seed >= 10) {
            Random rand = new Random();

            int hauteur_aleatoire = rand.nextInt(15, 26);
            int largeur_aleatoire = rand.nextInt(15, 26);

            initialiseDonjon("Le Sanctuaire du Hasard", largeur_aleatoire, hauteur_aleatoire);
            int nombreObstacles = rand.nextInt(7, 20);
            for (int i = 0; i < nombreObstacles; i++) {
                int x = rand.nextInt(3,largeur_aleatoire);
                int y = rand.nextInt(1, hauteur_aleatoire);
                placerObstacle(x, y);
            }

            for (int j = 0; j < getNombreJoueurs(); j++) {
                placerJoueur(j, 2, j * 2 + 2);
            }
            // Monstres et équipements
            for (int i = 0; i < rand.nextInt(3, 6); i++) {
                int posX = -1, posY = -1;
                creerMonstre("Abomination du Hasard", i + 1, rand.nextInt(5, 20), rand.nextInt(1, 10), rand.nextInt(5, 15), rand.nextInt(10, 30), rand.nextInt(5, 15), rand.nextInt(5, 15), rand.nextInt(5, 15), rand.nextInt(1, 20));
                while ((posX==-1 && posY==-1) || (caseOccupee(posX,posY))) {
                    posX = rand.nextInt(1,largeur_aleatoire);
                    posY = rand.nextInt(1,hauteur_aleatoire);
                }
                placerMonstre(i, posX, posY);
            }
            for (int i = 0; i < rand.nextInt(2, 5); i++) {
                int posX = -1, posY = -1;
                Equipement equipement = EnumEquipements.values()[rand.nextInt(EnumEquipements.values().length)].getEquipement();
                while ((posX==-1 && posY==-1) || (caseOccupee(posX,posY))) {
                    posX = rand.nextInt(1,largeur_aleatoire);
                    posY = rand.nextInt(1,hauteur_aleatoire);
                }
                placerEquipement(equipement, posX, posY);
            }
        }
    }
}
