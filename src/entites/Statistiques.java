package entites;

public class Statistiques {
    private int vie;
    private int force;
    private int dexterite;
    private int vitesse;
    private int initiative;

    public Statistiques() {
        this(0,0,0,0,0);
    }

    public Statistiques(int vie, int force, int dexterite, int vitesse, int initiative) {
        this.vie = vie;
        this.force = force;
        this.dexterite = dexterite;
        this.vitesse = vitesse;
        this.initiative = initiative;
    }

    public void additionne(Statistiques autre) {
        this.vie += autre.vie;
        this.force += autre.force;
        this.dexterite += autre.dexterite;
        this.vitesse += autre.vitesse;
        this.initiative += autre.initiative;
    }

    public void copier(Statistiques autre) {
        this.vie = autre.vie;
        this.force = autre.force;
        this.dexterite = autre.dexterite;
        this.vitesse = autre.vitesse;
        this.initiative = autre.initiative;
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
        return dexterite;
    }

    public void setDefense(int dexterite) {
        this.dexterite = dexterite;
    }

    public int getChance() {
        return vitesse;
    }

    public void setChance(int vitesse) {
        this.vitesse = vitesse;
    }

    public int getIntelligence() {
        return initiative;
    }

    public void setIntelligence(int initiative) {
        this.initiative = initiative;
    }
}
