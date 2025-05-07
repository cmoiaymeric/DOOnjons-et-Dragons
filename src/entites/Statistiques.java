package entites;

public class Statistiques {
    private int vie;
    private int force;
    private int defense;
    private int chance;
    private int intelligence;

    public Statistiques() {
        this(0,0,0,0,0);
    }

    public Statistiques(int vie, int force, int defense, int chance, int intelligence) {
        this.vie = vie;
        this.force = force;
        this.defense = defense;
        this.chance = chance;
        this.intelligence = intelligence;
    }

    public void additionne(Statistiques autre) {
        this.vie += autre.vie;
        this.force += autre.force;
        this.defense += autre.defense;
        this.chance += autre.chance;
        this.intelligence += autre.intelligence;
    }

    public void copier(Statistiques autre) {
        this.vie = autre.vie;
        this.force = autre.force;
        this.defense = autre.defense;
        this.chance = autre.chance;
        this.intelligence = autre.intelligence;
    }


    public int getVie() {
        return vie;
    }

    public void setVie(int vie) {
        this.vie = vie;
    }

    public int getForce() {
        return force;
    }

    public void setForce(int force) {
        this.force = force;
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public int getChance() {
        return chance;
    }

    public void setChance(int chance) {
        this.chance = chance;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public void setIntelligence(int intelligence) {
        this.intelligence = intelligence;
    }
}
