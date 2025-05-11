package jeu.entites;
import jeu.entites.races.*;
import jeu.equipements.*;

public class Guerrier extends Personnage {
  private String _classe;

  public Guerrier(String nom, Race race, Statistiques stats) {
    super(nom, race, stats);
    stats.setVie(20);

    _inventaire.add(new ArmureLegere("armure d'écailles",9));
    //NON TERMINÉ

  }
}