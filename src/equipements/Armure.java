package equipements;

public abstract class Armure extends Equipement {
    private int _armure;

    public Armure(String nom, int armure) {
        super(nom);
        this._armure = armure;
    }
}
