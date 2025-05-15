import jeu.*;
import jeu.entites.Obstacle;
import jeu.entites.personnages.Guerrier;
import jeu.entites.personnages.Joueur;
import jeu.entites.personnages.races.*;
import jeu.entites.equipements.*;

public class Main {
    public static void main(String args[]){

        Maitre maitre = new Maitre();
        maitre.initialiseDonjon("Quoicoubeh", 15,25);
        maitre.creerObstacle(12,20);
        maitre.creerObstacle(14,20);
        maitre.creerObstacle(4,12);

        Equipement epee1 = new Arme("Épée de vitesse", new De(6), 1, new Statistiques(0,0,0,10,0));
        Joueur p1 = new Guerrier("Jean",new Nain(), new Statistiques(0,10,10,10,10));
        p1.ajoutInventaire(epee1);
        p1.equiperArme(2);
        p1.equiperArme(4);
        p1.equiperArmure(1);
        System.out.println(p1);
        System.out.println(p1.affichePersonnage());


        Donjon donjonVide = new Donjon("le donjonVide" ,7,24);
        System.out.println(donjonVide.affiche());

        maitre.ajouteEntitesDonjon();
        System.out.println(maitre.afficheDonjon());
    }
}
