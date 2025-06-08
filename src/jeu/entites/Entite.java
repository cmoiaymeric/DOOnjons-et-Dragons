package jeu.entites;

import jeu.Position;

public abstract class Entite {
    protected String _nom;
    protected EnumEntites _typeEntite;

    protected Position _position;

    public Entite(String nom) {
        _nom = nom;
        _position = new Position();
        _typeEntite = null;
    }

    public String getNom() {
        return _nom;
    }
    // Ce qui va être affiché dans une case de donjon
    public String getPseudo() {
        String pseudo = _nom;
        if (_nom.length()>3) {
            pseudo = _nom.substring(0,3);
        }
        if (pseudo.length()<3) {
            pseudo+=" ";
        }
        if (pseudo.length()<3) {
            pseudo = " "+pseudo;
        }
        return pseudo;
    }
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
    public void setPosition(Position position) {
        _position = new Position(position);
    }

    public Position getPosition() {
        return (new Position(_position));
    }

    public int distanceEntre(Entite autre) {
        return _position.distanceEntre(autre._position);
    }
    public int distanceEntre(Position position) {return _position.distanceEntre(position);}
}
