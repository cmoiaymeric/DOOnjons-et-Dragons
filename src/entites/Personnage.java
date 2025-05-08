package entites;
import equipements.*;

public abstract class Personnage extends Entite {
  protected Race _race;
  protected ArrayList<Equipement> _inventaire;

  public Personnage(String nom, Race race, Statistiques statsMax) {
    super(nom,statsMax);
    _race = race;
    _inventaire = new ArrayList<Equipement>();
  }

}