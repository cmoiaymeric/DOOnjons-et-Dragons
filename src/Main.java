import jeu.*;
import jeu.entites.Obstacle;
import jeu.entites.personnages.EnumClasses;
import jeu.entites.personnages.Guerrier;
import jeu.entites.personnages.Joueur;
import jeu.entites.personnages.Monstre;
import jeu.entites.personnages.races.*;
import jeu.entites.equipements.*;

public class Main {
    public static void main(String args[]){

        Equipement epee1 = new Arme("Épée de vitesse", 6,1, 1, new Statistiques(0,0,0,10,0));
        Joueur p1 = new Guerrier("Jean",new Nain(), new Statistiques(0,10,10,10,10));
        p1.ajoutInventaire(epee1);
        p1.equiperArme(2);
        p1.equiperArme(4);
        p1.equiperArmure(1);
        System.out.println(p1.affichePersonnage());


        Maitre maitre = new Maitre();
        Maitre maitre2 = new Maitre();
        maitre.creerJoueur("Michel", 1,2,10,10,10,10);

        System.out.println();

        maitre.creerMonstre("Mechant",20,10,10,10,10);

        maitre2.initialiseDonjon("Quoicoufeur", 15,15);

        maitre.initialiseDonjon("Quoicoubeh", 18,25);
        maitre.placeObstacle(12,20);
        maitre.placeObstacle(14,20);
        maitre.placeObstacle(4,12);

        maitre.placeEquipement(epee1,4,4);

        maitre.placeJoueur(0,2,2);
        maitre.placeMonstre(0,10,13);

        System.out.println(maitre.afficheDonjon());
        System.out.println(maitre2.afficheDonjon());

        MaitreAfficheur m = new MaitreAfficheur();
        m.creerJoueurs();
    }
}
