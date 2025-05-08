package equipements;

public abstract class Arme extends Equipement {
    private De _degats;
    private int _portee;

    public Arme(String nom, De degats, int portee) {
        super(nom);
        this._degats = De(degats);
        this._portee = portee;
    }
}
