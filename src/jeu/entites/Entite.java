package jeu.entites;

import jeu.Position;

public abstract class Entite {
    protected String _nom;
    protected String _pseudo;
    protected EnumEntites _typeEntite;

    protected Position _position;

    public Entite(String nom) {
        _nom = nom;
        _pseudo = nom;
        if (nom.length()>3) {
            _pseudo = nom.substring(0,3);
        }
        _position = new Position();
        _typeEntite = null;
    }

    public String getNom() {
        return _nom;
    }
    public String getPseudo() {return _pseudo;}
    public EnumEntites getTypeEntite() {return _typeEntite;}

    public int getX() {
        return _position.x;
    }
    public int getY() {
        return _position.y;
    }

    public void setPosition(int x, int y) {
        _position = new Position(x,y);
    }

    public Position getPosition() {
        return (new Position(_position));
    }

    public int distanceEntre(Entite autre) {
        return _position.distanceEntre(autre._position);
    }
    public int distanceEntre(Position position) {return _position.distanceEntre(position);}
}
