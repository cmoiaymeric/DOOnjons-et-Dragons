package jeu.entites.personnages;
import jeu.ListeEntites;
import jeu.Statistiques;
import jeu.entites.personnages.races.*;
import jeu.entites.equipements.*;
import jeu.De;

public class Guerrier extends Joueur {
  private final static int PV = 20;

  public Guerrier(String nom, Race race, Statistiques stats) {
    super(nom, "Guerrier", race, stats);
    stats.setVie(PV);
    _pv=PV;

    ajoutInventaire(ListeEntites.getEquipement("épée longue"));
    ajoutInventaire(ListeEntites.getEquipement("cotte de maille"));
    ajoutInventaire(ListeEntites.getEquipement("arbalète légère"));

  }
}