package jeu.entites;
import jeu.Statistiques;
import jeu.entites.races.Race;
import jeu.equipements.*;

import java.util.ArrayList;

public abstract class Personnage extends Entite {
  protected String _classe;
  protected Race _race;
  protected ArrayList<Equipement> _inventaire;
  protected Armure _armureEquipee;
  protected Arme _armeEquipee;

  public Personnage(String nom, String classe,Race race, Statistiques stats) {
    super(nom, stats);
    _classe = classe;
    _race = race;
    _stats.additionne(_race.getStats());
    _inventaire = new ArrayList<Equipement>();
    _armureEquipee=null;
    _armeEquipee=null;
  }

  @Override
  public String toString() {
    return _nom+" ("+_race.getNom()+" ";
  }

  public String affichePersonnage() {
    String txt = _nom+"\n";
    txt+="\tVie : "+_pv+"/"+_stats.getVie()+"\n";
    txt+="\tArmure : "+ (_armureEquipee != null ? _armureEquipee.getNom() : "aucune")+"\n";
    txt+="\tArme : "+ (_armeEquipee != null ? _armeEquipee.getNom() : "aucune")+"\n";
    txt+="\tInventaire : azerty\n";
    txt+="\tForce : "+_stats.getForce()+"\n";
    txt+="\tDextérité : "+_stats.getDexterite()+"\n";
    txt+="\tVitesse : "+_stats.getVitesse()+"\n";

    return txt;
  }


  public void ajoutInventaire(Equipement equipement) {
    _inventaire.add(equipement);
  }

}