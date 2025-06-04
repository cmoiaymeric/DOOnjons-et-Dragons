package jeu.entites;

import jeu.Couleur;

public class Obstacle extends Entite {
    public Obstacle(int posX, int posY) {
        super("Obstacle");
        _typeEntite = EnumEntites.OBSTACLE;
        setPosition(posX,posY);
    }

    @Override
    public String getPseudo() {
        return (Couleur.fondBlanc("   "));
    }
}
