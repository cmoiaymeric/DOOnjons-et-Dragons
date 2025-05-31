package jeu.entites;

import jeu.Position;
import jeu.Statistiques;

public abstract class Entite {
    protected String _nom;
    protected String _pseudo;

    protected Position _position;

    public Entite(String nom) {
        _nom = nom;
        _pseudo = nom;
        if (nom.length()>3) {
            _pseudo = nom.substring(0,3);
        }
        _position = new Position();
    }

    public String getNom() {
        return _nom;
    }
    public String getPseudo() {return _pseudo;}

    public int getX() {
        return _position.x;
    }
    public int getY() {
        return _position.y;
    }

    public void setPosition(int x, int y) {
        _position = new Position(x,y);
    }

    public int[] getPosition() {
        int[] position = new int[2];
        position[0] = _position.x;
        position[1] = _position.y;
        return position;
    }

    public int distanceEntre(Entite autre) {
        return _position.distanceEntre(autre._position);
    }
}
