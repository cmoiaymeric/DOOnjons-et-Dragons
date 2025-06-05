package jeu.entites.personnages;
import jeu.Statistiques;
import jeu.entites.personnages.races.*;
import jeu.entites.equipements.*;

public class Guerrier extends Joueur {
  private final static int PV = 20;

  public Guerrier(String nom, Race race, Statistiques stats) {
    super(nom, "Guerrier", race, stats);
    stats.setVie(PV);
    _pv=PV;

    ajoutInventaire(EnumEquipements.EPEE_LONGUE.getEquipement());
    ajoutInventaire(EnumEquipements.COTTE_DE_MAILLE.getEquipement());
    ajoutInventaire(EnumEquipements.ARBALETE_LEGERE.getEquipement());

  }
}