import jeu.De;
import jeu.Donjon;
import jeu.Position;
import jeu.Statistiques;
import jeu.entites.personnages.Guerrier;
import jeu.entites.personnages.Joueur;
import jeu.entites.personnages.races.*;
import jeu.entites.equipements.*;

public class Main {
    public static void main(String args[]){

        Equipement epee1 = new Arme("Épée de vitesse", new De(6), 1, new Statistiques(0,0,0,10,0));
        Joueur p1 = new Guerrier("Jean",new Nain(), new Statistiques(0,10,10,10,10));
        p1.ajoutInventaire(epee1);
        p1.equiperArme(2);
        p1.equiperArme(4);
        p1.equiperArmure(1);
        System.out.println(p1);
        System.out.println(p1.affichePersonnage());

        Donjon donjon = new Donjon("le donjon",15,15);
        donjon.place(p1, new Position(2,1));
        System.out.println(donjon.affiche());

    }
}
