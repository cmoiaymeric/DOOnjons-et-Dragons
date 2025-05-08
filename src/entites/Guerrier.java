package entites;

public class Guerrier extends Personnage {
  private String _classe;

  public Guerrier(String nom, Race race) {
    Statistiques statsMax = new Statistiques(20,0,0,0,0);
    super(nom, race, statsMax);

    _inventaire.add(new ArmureLourde());

    //NON TERMINÉ
  }
}