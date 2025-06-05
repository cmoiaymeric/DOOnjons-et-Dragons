import jeu.*;

public class Main {
    public static void main(String args[]){

        MaitreAfficheur m = new MaitreAfficheur();
        m.creerJoueurs();
        m.creerDonjon();
        m.equiperJoueurs();
        m.defInitiative();
        m.jeu();

    }
}
