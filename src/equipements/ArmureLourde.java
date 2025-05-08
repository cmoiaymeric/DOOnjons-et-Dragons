package equipements;

import entites.Statistiques;

public class ArmureLourde extends Armure {
    private final int malusVitesse = -4;

    public ArmureLourde(String nom, int armure, Statistiques statsArmure) {
        super(nom, armure);
        statsArmure.setVitesse(malusVitesse);
    }
}
