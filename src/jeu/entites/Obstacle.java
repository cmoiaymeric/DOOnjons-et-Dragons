package jeu.entites;

import jeu.Couleur;

import java.awt.*;

public class Obstacle extends Entite {
    public Obstacle(int posX, int posY) {
        super("Obstacle");
        _pseudo = (Couleur.fondBlanc("   "));
        setPosition(posX,posY);
    }
}
