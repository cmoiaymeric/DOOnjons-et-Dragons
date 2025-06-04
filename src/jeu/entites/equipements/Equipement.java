package jeu.entites.equipements;

import jeu.Statistiques;
import jeu.entites.Entite;
import jeu.entites.EnumEntites;

public abstract class Equipement extends Entite {
    protected TypesEquipement _type;
    protected Statistiques _bonusStats;
    protected int _bonus;

    public Equipement(String nom, TypesEquipement type, Statistiques bonus) {
        super(nom);
        _type = type;
        _bonusStats = bonus;
        _bonus = 0;
        _typeEntite= EnumEntites.EQUIPEMENT;
    }

    public String getNom() {return _nom;}
    public Statistiques getBonusStats() {
        return _bonusStats;
    }
    public int getBonus() {return _bonus;}
    public void ajouteBonus(Statistiques bonusStats, int bonus) {
        _bonusStats.additionne(bonusStats);
        _bonus+=bonus;
    }

    public TypesEquipement getType() {
        return _type;
    }
}
