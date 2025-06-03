package jeu.entites;

import jeu.Couleur;

public class Obstacle extends Entite {
    public Obstacle(int posX, int posY) {
        super("Obstacle");
        _pseudo = (Couleur.fondBlanc("   "));
        _typeEntite = EnumEntites.OBSTACLE;
        setPosition(posX,posY);
    }
}
