package jeu.entites.equipements;

public enum EnumEquipements {
    COTTE_DE_MAILLE(new ArmureLourde("Cotte de maille", 11)),
    EPEE_LONGUE(new ArmeLourde("Épée longue", 8, 1)),
    ARBALETE_LEGERE(new ArmeDistance("Arbalète légère", 8, 1, 16)),
    ARMURE_ECAILLES(new ArmureLegere("Armure d'écailles", 9)),
    MASSE_ARME(new ArmeLegere("Masse d'arme", 6, 1)),
    BATON(new ArmeLegere("Bâton", 6, 1)),
    FRONDE(new ArmeDistance("Fronde", 4, 1, 6)),
    RAPIERE(new ArmeLourde("Rapière", 8, 1)),
    ARC_COURT(new ArmeDistance("Arc court", 6, 1, 16)),
    EPEE_DEUX_MAINS(new ArmeLourde("Épée à deux mains", 6, 2));


    private final Equipement equipement;

    EnumEquipements(Equipement equipement) {
        this.equipement = equipement;
    }

    public Equipement getEquipement() {
        return equipement;
    }
}
