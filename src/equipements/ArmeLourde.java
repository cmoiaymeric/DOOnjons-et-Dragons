package equipements;

import entites.Statistiques;

public class ArmeLourde extends Arme{
    private final int malusVitesse = -2;
    private final int bonusForce = 4;

    public ArmeLourde(String nom, De degats, int portee, Statistiques statsArme) {
        super(nom, degats, portee);
        statsArme.setVitesse(malusVitesse);
        statsArme.setForce(bonusForce);
    }
}
