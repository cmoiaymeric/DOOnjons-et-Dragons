import jeu.De;
import jeu.Statistiques;
import jeu.entites.personnages.Guerrier;
import jeu.entites.personnages.Personnage;
import jeu.entites.personnages.races.*;
import jeu.equipements.*;
import jeu.Donjon;

public class Main {
    public static void main(String args[]){

        Equipement epee1 = new Arme("Épée de vitesse", new De(6), 1, new Statistiques(0,0,0,10,0));
        Personnage p1 = new Guerrier("Jean",new Nain(), new Statistiques(0,10,10,10,10));
        p1.ajoutInventaire(epee1);
        p1.equiperArme(2);
        p1.equiperArme(4);
        p1.equiperArmure(1);
        System.out.println(p1);
        System.out.println(p1.affichePersonnage());

        Donjon test = new Donjon();
        System.out.println("Largeur : " + test.getLargeur());
        System.out.println("Hauteur : " + test.getHauteur());
        test.creerCarte();
    }
}