package jeu.entites.equipements;

import jeu.Statistiques;
import jeu.entites.Entite;

public abstract class Equipement extends Entite {
    protected TypesEquipement _type;
    protected Statistiques _bonus;

    public Equipement(String nom, TypesEquipement type, Statistiques bonus) {
        super(nom);
        _type = type;
        _bonus = bonus;
    }

    public Statistiques getBonus() {
        return _bonus;
    }
    public void ajouteBonus(Statistiques stats) {_bonus.additionne(stats);}

    public TypesEquipement getType() {
        return _type;
    }
}
