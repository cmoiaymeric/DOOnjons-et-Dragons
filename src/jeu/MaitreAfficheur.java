package jeu;

import java.util.Scanner;

public class MaitreAfficheur {
    private Maitre MAITRE = new Maitre();
    private Scanner scanner;
    public MaitreAfficheur() {
        scanner = new Scanner(System.in);
    }

    public void creerJoueurs() {
        System.out.println("Nombre de joueur : ");
        int nbJoueur = scanner.nextInt();
        for (int i=0; i<nbJoueur; i++) {
            System.out.println("Joueur "+(i+1)+", choisissez un nom : ");
            String nom = scanner.nextLine();
            System.out.println("Choisissez une race : ");
            int race = 0;
            while (0 < race && race < 5) {
                race = scanner.nextInt();
            }
            System.out.println("Choisissez une classe : ");
            int classe = 0;
            while (0<classe && classe<5) {
                classe = scanner.nextInt();
            }

            System.out.println("Lancez un dé pour la force : ");
            int force = De.lancer(4,4);
            System.out.println("Vous avez fait "+force);

            System.out.println("Lancez un dé pour la dextérité : ");
            int dexterite = De.lancer(4,4);
            System.out.println("Vous avez fait "+dexterite);

            System.out.println("Lancez un dé poour la vitesse : ");
            int vitesse = De.lancer(4,4);
            System.out.println("Vous avez fait "+vitesse);

            System.out.println("Lancez un dé pour l'initiative : ");
            int initiative = De.lancer(4,4);
            System.out.println("Vous avez fait "+initiative);

            MAITRE.creerJoueur(nom,classe,race,force,dexterite,vitesse,initiative);
            MAITRE.afficherJoueur(i);
            System.out.println();
        }
    }
}
