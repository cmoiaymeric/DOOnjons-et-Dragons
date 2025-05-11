package jeu.entites;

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

    public void soustrait(Statistiques autre) {
        this.vie -= autre.vie;
        this.force -= autre.force;
        this.dexterite -= autre.dexterite;
        this.vitesse -= autre.vitesse;
        this.initiative -= autre.initiative;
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

    public int getDexterite() {
        return dexterite;
    }

    public void setDexterite(int dexterite) {
        this.dexterite = dexterite;
    }

    public int getVitesse() {
        return vitesse;
    }

    public void setVitesse(int vitesse) {
        this.vitesse = vitesse;
    }

    public int getInitiative() {
        return initiative;
    }

    public void setInitiative(int initiative) {
        this.initiative = initiative;
    }
}
