package entites;
import entites.races.*;
import equipements.*;

public class Guerrier extends Personnage {
  private String _classe;

  public Guerrier(String nom, Race race) {
    super(nom, race, new Statistiques(20,0,0,0,0));

    _inventaire.add(new ArmureLourde("cote",2, new Statistiques()));
    //NON TERMINÉ

  }
}