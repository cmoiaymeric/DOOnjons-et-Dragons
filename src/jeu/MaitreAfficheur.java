package jeu;

import java.util.Scanner;

public class MaitreAfficheur {
    private Maitre MAITRE = new Maitre();
    private Scanner scanner;
    public MaitreAfficheur() {
        scanner = new Scanner(System.in);
    }

    public void creerJoueurs() {
        System.out.println("--- CRÉATION DES JOUEURS ---");
        System.out.println("Nombre de joueur : ");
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

    public void creerDonjon() {
        System.out.println("--- CRÉATION D'UN DONJON ---");
        System.out.println("Entrez le nom du donjon : ");
        String nomDonjon = scanner.next();

        System.out.println("Entrez la largeur du donjon (entre 15 et 25) : ");
        int largeur = scanner.nextInt();
        while (largeur < 15 || 25 < largeur) {
            System.out.println("Entrée invalide");
            largeur = scanner.nextInt();
        }
        System.out.println("Entrez la hauteur du donjon (entre 15 et 25) : ");
        int hauteur = scanner.nextInt();
        while (hauteur < 15 || 25 < hauteur) {
            System.out.println("Entrée invalide");
            hauteur = scanner.nextInt();
        }
        MAITRE.initialiseDonjon(nomDonjon,largeur,hauteur);
        placerObstables(hauteur,largeur);
    }

    public void creerMonstres() {
        System.out.println("--- CRÉATION DES MONSTRES ---");
        System.out.println("Entrez le nombre de monstres à créer");
        int nbMonstre = scanner.nextInt();
    }

    public void placerObstables(int hauteurMax, int largeurMax){

        System.out.println("--- PLACEMENT DES OBSTACLES ---");

        boolean stopPlacer = false;
        while (!stopPlacer) {

            System.out.println(MAITRE.afficheDonjon());
            System.out.println("Taper \"end\" pour arrêter de placer des obstacles");
            System.out.println("Pour placer un obstacle entrez le couple lettre, chiffre (ex: A1) : ");
            String Obstacle = scanner.next();

            if (Obstacle.equals("end")) {
                stopPlacer = true;
            }

            else {
                System.out.println("Pour placer un obstacle entrez le couple lettre, chiffre (ex: A1) : \n");

                if (Obstacle.length() >= 2) {
                    int posX = Obstacle.charAt(0) - 64;
                    int posY = Integer.parseInt(Obstacle.substring(1));
                    if ((posX > 0 && posX <= largeurMax) && (posY > 0 && posY <= hauteurMax)) {
                        MAITRE.placerObstacle(posX, posY);
                    }
                    else{
                        System.out.println("Coordonnés invalides\n");
                    }
                } else {
                    System.out.println("Coordonnées invalides, réessayez.");
                }
            }
        }
        System.out.println(MAITRE.afficheDonjon());
    }
}
