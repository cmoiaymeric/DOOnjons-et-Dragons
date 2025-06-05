import jeu.*;

public class Main {
    public static void main(String args[]){

        MaitreAfficheur m = new MaitreAfficheur(new Maitre());
        m.creerJoueurs();
        m.creerDonjon();
        m.equiperJoueurs();
        m.defInitiative();
        m.jeu();

    }
}
