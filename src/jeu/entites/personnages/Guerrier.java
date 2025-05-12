package jeu.entites.personnages;
import jeu.Statistiques;
import jeu.entites.personnages.races.*;
import jeu.equipements.*;
import jeu.De;

public class Guerrier extends Personnage {
  private final static int PV = 20;

  public Guerrier(String nom, Race race, Statistiques stats) {
    super(nom, "Guerrier", race, stats);
    stats.setVie(PV);
    _pv=PV;

    ajoutInventaire(new ArmureLourde("Cotte de maille", 11));
    ajoutInventaire(new ArmeLourde("Épée longue", new De(8)));
    ajoutInventaire(new ArmeDistance("Arbalète légère",new De(8),16));

  }
}