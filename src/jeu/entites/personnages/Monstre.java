package jeu.entites.personnages;

import jeu.Couleur;
import jeu.Statistiques;
import jeu.entites.personnages.Personnage;

public class Monstre extends Personnage {
    private int _numero;
    private int _degats;
    private int _portee;

    public Monstre(String nom, int degats, int portee, Statistiques statsMax) {
        super(nom, statsMax);
        _numero = 1;
        _degats = degats;
        _portee = portee;
    }

    public Monstre (Monstre autre, int numero) {
        this(autre.getNom(), autre._degats, autre._portee, autre._stats);
        _numero = numero;
    }

    public String getPseudo() {
        return Couleur.rouge(super.getPseudo());
    }


    public String afficherMonstre() {
        String txt = getNom()+" : \n";
        txt+="\tVie : "+_pv+"/"+_stats.getVie()+"\n";
        txt+="\tDegats : "+_degats+"\n";
        txt+="\tPortée : "+_portee+"\n";
        txt+="\tForce : "+_stats.getForce()+"\n";
        txt+="\tDextérité : "+_stats.getDexterite()+"\n";
        txt+="\tVitesse : "+_stats.getVitesse()+"\n";

        return txt;
    }
}
