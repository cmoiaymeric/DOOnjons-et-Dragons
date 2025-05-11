package jeu.entites;
import jeu.entites.races.Race;
import jeu.equipements.*;

import java.util.ArrayList;

public abstract class Personnage extends Entite {
  protected Race _race;
  protected ArrayList<Equipement> _inventaire;
  protected Armure _armureEquipee;
  protected Arme _armeEquipee;

  public Personnage(String nom, Race race, Statistiques stats) {
    super(nom, stats);
    _race = race;
    _stats.additionne(_race.getStats());
    _inventaire = new ArrayList<Equipement>();
    _armureEquipee=null;
    _armeEquipee=null;
  }

  @Override
  public String toString() {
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

}