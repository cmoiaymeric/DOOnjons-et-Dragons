import jeu.De;
import jeu.entites.Guerrier;
import jeu.entites.Personnage;
import jeu.entites.Statistiques;
import jeu.entites.races.Nain;
import jeu.equipements.ArmeLourde;
import jeu.equipements.ArmureLourde;
import jeu.equipements.Equipement;

public class Main {
    public static void main(String args[]){

        Equipement epee1 = new ArmeLourde("epee", new De(6));
        Personnage p1 = new Guerrier("Jean",new Nain(), new Statistiques(0,5,5,5,5));
        System.out.println(p1.affichePersonnage());

    }
}