package jeu.entites;

public class Obstacle extends Entite {
    public Obstacle(int posX, int posY) {
        super("Obstacle");
        _pseudo = "[^]";
        setPosition(posX,posY);
    }
}
