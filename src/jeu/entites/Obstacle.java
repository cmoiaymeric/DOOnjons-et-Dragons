package jeu.entites;

public class Obstacle extends Entite {
    public Obstacle(int posX, int posY) {
        super("Obstacle");
        _pseudo = "[^]";
        _typeEntite = EnumEntites.OBSTACLE;
        setPosition(posX,posY);
    }
}
