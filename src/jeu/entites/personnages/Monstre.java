package jeu.entites.personnages;

import jeu.Couleur;
import jeu.Position;
import jeu.Statistiques;
import jeu.entites.EnumEntites;

public class Monstre extends Personnage {
    private int _numero;
    private int _degats;
    private int _portee;
    private int _armure;

    public Monstre(String nom, int numero, int degats, int portee, int armure, Statistiques statsMax) {
        super(nom, statsMax);
        _numero = numero;
        _degats = degats;
        _portee = portee;
        _armure = armure;
        _typeEntite = EnumEntites.MONSTRE;
    }

    public String getPseudo() {
        return Couleur.rouge(super.getPseudo().substring(0,2)+getNumero());
    }
    public int getNumero() {return _numero;}
    @Override
    public String getNom() { return super.getNom()+" "+getNumero();}
    public int getArmure() {return _armure;}
    @Override
    public int getPortee() {return _portee;}
    @Override
    public int getPuissance() {return getPortee() > 1 ? getStats().getDexterite() : getStats().getForce();}
    @Override
    public int getFacesDe() {return _degats;}
    @Override
    public int getNombreDe() {return 1;}

    @Override
    public String toString() {
        return getNom()+" ("+_pv+"/"+_stats.getVie()+")";
    }


    @Override
    public String afficher() {
        String txt = getNom()+" numéro "+getNumero()+" : \n";
        txt+="\tVie : "+_pv+"/"+_stats.getVie()+"\n";
        txt+="\tDegats : "+_degats+"\n";
        txt+="\tPortée : "+_portee+"\n";
        txt+="\tForce : "+_stats.getForce()+"\n";
        txt+="\tDextérité : "+_stats.getDexterite()+"\n";
        txt+="\tVitesse : "+_stats.getVitesse()+"\n";

        return txt;
    }

    public boolean attaquer(Joueur j, int resultatJet) {

        int statUtil = _portee > 1 ? _stats.getDexterite() : _stats.getForce();

        if (resultatJet + statUtil < j.getArmure()) {
            if (this.distanceEntre(j.getPosition()) <= this._portee) {
                j.setPv(j.getPv() - this._degats);
                return true;
            }
        }
        return false;
    }
}
