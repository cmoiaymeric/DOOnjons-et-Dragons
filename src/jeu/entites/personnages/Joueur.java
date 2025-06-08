package jeu.entites.personnages;
import jeu.Couleur;
import jeu.Position;
import jeu.Statistiques;
import jeu.entites.EnumEntites;
import jeu.entites.personnages.races.Race;
import jeu.entites.equipements.*;

import java.util.ArrayList;

public abstract class Joueur extends Personnage {
    protected String _classe;
    protected Race _race;
    protected ArrayList<Equipement> _inventaire;
    protected int _armureEquipee;
    protected int _armeEquipee;

    public Joueur(String nom, String classe,Race race, Statistiques stats) {
        super(nom, stats);
        _classe = classe;
        _race = race;
        _stats.additionne(_race.getStats());    // ajoute les caractéritiques supplémentaires de la race
        _inventaire = new ArrayList<Equipement>();
        _armureEquipee=-1;  // Aucune armure équipée par défaut
        _armeEquipee=1;     // Arme 1 équipée par défaut
        _typeEntite = EnumEntites.JOUEUR;
    }

    public String getPseudo() {
        return Couleur.bleu(super.getPseudo());
    }   // Ce qui s'affiche dans une case de donjon

    @Override
    public String toString() {
        return getNom()+" ("+_race.getNom()+" "+_classe+", "+_pv+"/"+_stats.getVie()+")";
    }

    @Override
    public String afficher() {
        String txt = getNom()+" : \n";
        txt+="\tVie : "+_pv+"/"+_stats.getVie()+"\n";
        txt+="\tArmure : "+ (_armureEquipee != -1 ? getArmureEquipee().getNom() : "aucune")+"\n";
        txt+="\tArme : "+ (_armeEquipee != -1 ? getArmeEquipee().getNom() : "aucune")+"\n";
        txt+="\tInventaire : "+afficheInventaire()+"\n";
        txt+="\tForce : "+_stats.getForce()+"\n";
        txt+="\tDextérité : "+_stats.getDexterite()+"\n";
        txt+="\tVitesse : "+_stats.getVitesse()+"\n";

        return txt;
    }


    public void ajoutInventaire(Equipement equipement) {
        _inventaire.add(equipement);
    }

    // Équipe l'équipement à l'indice de l'inventaire, et renvoie true si cela a fonctionné
    public boolean equiperEquipement(int indice) {
        if (indice > _inventaire.size() && indice < 1) {return false;}
        if (_inventaire.get(indice-1).getType() == TypesEquipement.ARME) {
            Arme arme = (Arme) _inventaire.get(indice-1);
            if (_armeEquipee > -1) {
                Arme equipee = (Arme) _inventaire.get(_armeEquipee - 1);
                _stats.soustrait(equipee.getBonusStats());
            }
            _stats.additionne(arme.getBonusStats());
            _armeEquipee = indice;
            return true;
        } else if (_inventaire.get(indice-1).getType() == TypesEquipement.ARMURE) {
            Armure armure = (Armure) _inventaire.get(indice-1);
            if (_armureEquipee > -1) {
                Armure equipee = (Armure) _inventaire.get(_armureEquipee - 1);
                _stats.soustrait(equipee.getBonusStats());
            }
            _stats.additionne(armure.getBonusStats());
            _armureEquipee = indice;
            return true;
        }
        return false;
    }

    public Arme getArmeEquipee() {
        return (Arme) _inventaire.get(_armeEquipee-1);
    }
    public Armure getArmureEquipee() {
        return (Armure) _inventaire.get(_armureEquipee-1);
    }
    @Override
    public int getArmure(){
        return _armureEquipee == -1 ? 0 : getArmureEquipee().getArmure();
    }
    @Override
    public int getPortee() {return getArmeEquipee().getPortee();}
    @Override
    public int getPuissance() {return getPortee() > 1 ? getStats().getDexterite() : getStats().getForce();}     // Renvoie la force ou la dextérité, en fonction de la portee
    @Override
    public int getFacesDe() {return getArmeEquipee().getFacesDe();}     // Renvoie le nombre de faces du dé pour les dégats
    @Override
    public int getNombreDe() {return getArmeEquipee().getNombreDe();}   // Renvoie le nombre de dé pour les dégats

    // Ajoute les stats et le bonus sur l'arme à l'indiceInventaire
    public boolean ajouteStatsArme(int indiceInventaire, Statistiques stats, int bonus) {
        if (_inventaire.get(indiceInventaire-1).getType() == TypesEquipement.ARME) {
            _inventaire.get(indiceInventaire-1).ajouteBonus(stats, bonus);
            return true;
        }
        return false;
    }

    public String afficheInventaire() {
        String txt = "";
        for (int i=0; i<_inventaire.size(); i++) {
            txt+="["+(i+1)+"] "+_inventaire.get(i).getNom()+" ";
        }
        return txt;
    }

    @Override
    public int attaquer(Personnage p, int degats) {
        int degTotal = degats + getArmeEquipee().getBonus();
        return p.subir(degTotal);
    }

}