import jeu.*;
import jeu.entites.personnages.Guerrier;
import jeu.entites.personnages.Joueur;
import jeu.entites.personnages.races.*;
import jeu.entites.equipements.*;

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
