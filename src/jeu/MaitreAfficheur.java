package jeu;

import java.util.Scanner;

public class MaitreAfficheur {
    private Maitre MAITRE = new Maitre();
    private Scanner scanner;
    public MaitreAfficheur() {
        scanner = new Scanner(System.in);
    }

    public void creerJoueurs() {

        System.out.print("Nombre de joueur : ");
        int nbJoueur = scanner.nextInt();
        while (nbJoueur < 1) {
            System.out.println("Entrée invalide");
            nbJoueur = scanner.nextInt();
        }

        for (int i=0; i<nbJoueur; i++) {
            System.out.println("Joueur "+(i+1)+", choisissez un nom : ");
            String nom = scanner.next();

            System.out.println("Choisissez une race parmi la liste suivante :  1. Humain  2. Nain  3. Elfe  4. Halfelin");
            System.out.print("Votre choix : ");
            int race = scanner.nextInt();

            while (race < 1 || 4 < race) {
                System.out.println("Entrée invalide");
                race = scanner.nextInt();
            }
            System.out.println("Choisissez une classe parmi les suivantes :  1. Guerrier  2. Clerc  3. Magicien  4. Roublard");
            System.out.print("Votre choix : ");
            int classe = scanner.nextInt();

            while (classe < 1 || 4 < classe) {
                System.out.println("Entrée invalide");
                classe = scanner.nextInt();
            }

            System.out.println("Lancez un 4d4 pour la force : ");
            int force = De.lancer(4,4);
            System.out.println("Vous avez fait " + force);

            System.out.println("Lancez un 4d4 pour la dextérité : ");
            int dexterite = De.lancer(4,4);
            System.out.println("Vous avez fait " + dexterite);

            System.out.println("Lancez un 4d4 poour la vitesse : ");
            int vitesse = De.lancer(4,4);
            System.out.println("Vous avez fait " + vitesse);

            System.out.println("Lancez un 4d4 pour l'initiative : ");
            int initiative = De.lancer(4,4);
            System.out.println("Vous avez fait " + initiative);

            MAITRE.creerJoueur(nom,classe,race,force+3,dexterite+3,vitesse+3,initiative+3);
            System.out.println("\n"+MAITRE.afficherJoueur(i)+"\n");
        }
    }
}
