package jeu.entites.personnages;

import jeu.Position;
import jeu.Statistiques;
import jeu.entites.Entite;
import jeu.entites.EnumEntites;
import jeu.sort.Sort;

import java.util.ArrayList;
import java.util.List;

public abstract class Personnage extends Entite {
    protected Statistiques _stats;
    protected int _pv;

    protected List<Sort> _sorts;

    public Personnage(String nom, Statistiques stats) {
        super(nom);
        _stats = stats;
        _pv = _stats.getVie();
        _typeEntite= EnumEntites.PERSONNAGE;
        _sorts = new ArrayList<>();
    }

    public int getPv() {
        return _pv;
    }
    public void setPv(int pv) {
        _pv = pv;
    }

    public Statistiques getStats() {
        return _stats;
    }
    public int getArmure() {return 0;}
    public int getPortee() {return 0;}
    public int getPuissance() {return 0;}
    public int getFacesDe() {return 0;}     // Renvoie le nombre de faces du dé pour les dégats
    public int getNombreDe() {return 0;}    // Renvoie le nombre de dé pour les dégats
    public int getNombreSorts() {return _sorts.size();}
    public Sort getSort(int indice) {return _sorts.get(indice);}
    public void ajouteSort(Sort sort) {_sorts.add(sort);}

    // Renvoie les informations et stats du perso
    public String afficher() {
        String txt = getNom()+" : \n";
        txt+="\tVie : "+_pv+"/"+_stats.getVie()+"\n";
        txt+="\tForce : "+_stats.getForce()+"\n";
        txt+="\tDextérité : "+_stats.getDexterite()+"\n";
        txt+="\tVitesse : "+_stats.getVitesse()+"\n";

        return txt;
    }

    // Teste si le perso à la vitesse pour se déplacer sur la case x;y, si oui l'effectue
    public boolean seDeplacer(int posX, int posY) {
        if (this.distanceEntre(new Position(posX,posY)) <= this.getStats().getVitesse()/3) {
            this.setPosition(posX,posY);
            return true;
        }
        return false;
    }

    // Teste si la position est à portée d'attaque du perso
    public boolean aPorteeDAttaque(Position position) {
        return distanceEntre(position) <= getPortee();
    }

    // Teste si le perso perce l'armure de la cible p, en fonction du resultat au jet de dés
    public boolean perceArmure(Personnage p, int resultatJet) {
        return (resultatJet+getPuissance() >= p.getArmure());
    }

    // Fait subir les degats à la cible p, et renvoie les degats subis
    public int attaquer(Personnage p, int degats) {
        return p.subir(degats);
    }

    // Subi des degats, et renvoie ce qui a été subit
    public int subir(int degats) {
        int pvAvant = _pv;
        _pv -=degats;
        if (_pv < 0) {_pv = 0;}
        return pvAvant - _pv;
    }

    //Lance le sort à l'indiceSort de ceux du perso, sur le personnage cible
    public String lancerSort(int indiceSort, Personnage cible, int resultatJet) {
        return getSort(indiceSort).lancerSort(this, cible, resultatJet);
    }
}
