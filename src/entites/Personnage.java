package entites;
import entites.races.Race;
import equipements.*;

import java.util.ArrayList;

public abstract class Personnage extends Entite {
  protected Race _race;
  protected ArrayList<Equipement> _inventaire;

  public Personnage(String nom, Race race, Statistiques statsMax) {
    super(nom,statsMax);
    _race = race;
    _inventaire = new ArrayList<Equipement>();
  }

}