package entites;

public abstract class Entite {
    protected String _nom;
    protected Statistiques _statsMax;
    protected Statistiques _stats;

    public Entite(String nom, Statistiques statsMax) {
        _nom = nom;
        _statsMax = statsMax;
        _stats = new Statistiques();
        _stats.copier(statsMax);
    }
}
