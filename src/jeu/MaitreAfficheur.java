package jeu;

import jeu.entites.personnages.Joueur;
import jeu.entites.personnages.Monstre;

import java.util.Scanner;

public class MaitreAfficheur {
    private Maitre MAITRE = new Maitre();
    private Scanner scanner;
    public MaitreAfficheur() {
        scanner = new Scanner(System.in);
    }

    public Position demandeCoordonnees(int largeurMax, int hauteurMax) {
        boolean valide = false;
        int posX = 0;
        int posY = 0;
        while (!valide) {
            String input = scanner.next();
            //input = input.replaceAll("\\s+","");
            posX = input.charAt(0) - 64;
            posY = Integer.parseInt(input.substring(1));
            if ((posX > 0 && posX <= largeurMax) && (posY > 0 && posY <= hauteurMax) && !MAITRE.caseOccupee(posX,posY)) {
                valide = true;
            }
            else{
                System.out.println("Coordonnées invalides\n");
            }
        }
        return new Position(posX,posY);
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
        placerObstables(largeur,hauteur);
        creerMonstres();
        placerJoueurs(largeur,hauteur);
        placerMonstres(largeur,hauteur);
        placerEquipements(largeur,hauteur);
        System.out.println(MAITRE.afficheDonjon());
    }

    private void creerMonstres() {
        System.out.println("--- CRÉATION DES MONSTRES ---");
        System.out.println("Entrez le nombre de monstres à créer");
        int nbMonstre = scanner.nextInt();

        for (int i=1; i<=nbMonstre; i++) {
            System.out.println("Entrez un nom d'espèce pour votre monstre "+i);
            String nom = scanner.next();

            System.out.println("Entrez la portée de ses attaques (1 pour du corps à corps)");
            int portee = scanner.nextInt();

            System.out.println("Entrez les dégats du monstres");
            int degats = scanner.nextInt();

            System.out.println("Entrez les pv du monstre");
            int pv = scanner.nextInt();
            System.out.println("Entrez la force du monstre");
            int force = scanner.nextInt();
            System.out.println("Entrez la dexterité du monstre");
            int dexterite = scanner.nextInt();
            System.out.println("Entrez la vitesse du monstre");
            int vitesse = scanner.nextInt();
            System.out.println("Entrez la initiative du monstre");
            int initiative = scanner.nextInt();

            MAITRE.creerMonstre(nom, degats, portee, pv, force, dexterite, vitesse, initiative);
            System.out.println(ListeEntites.getMonstre(i-1).afficherMonstre());
        }
    }

    private void placerObstables(int largeurMax, int hauteurMax){

        System.out.println("--- PLACEMENT DES OBSTACLES ---");

        boolean stopPlacer = false;
        while (!stopPlacer) {

            System.out.println(MAITRE.afficheDonjon());
            System.out.println("Taper \"end\" pour arrêter de placer des obstacles");
            System.out.println("Pour placer un obstacle entrez le couple lettre, chiffre (ex: A1) : ");
            String Obstacle = scanner.nextLine();

            if (Obstacle.equals("end")) {
                stopPlacer = true;
            }

            else {
                System.out.println("Pour placer un obstacle entrez le couple lettre, chiffre (ex: A1) : \n");

                if (Obstacle.length() >= 2) {
                    Obstacle = Obstacle.replaceAll("\\s+","");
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

    private void placerJoueurs(int largeurMax, int hauteurMax) {
        System.out.println("--- PLACEMENT DES JOUEURS ---");

        for (int i=0; i<ListeEntites.getNombreJoueurs(); i++) {
            System.out.println(MAITRE.afficheDonjon());
            System.out.println("Entrez les coordonnées (du type <A1>) pour ce joueur : ");
            System.out.println(ListeEntites.getJoueur(i));
            Position pos = demandeCoordonnees(largeurMax, hauteurMax);
            MAITRE.placerJoueur(i,pos.x,pos.y);
        }
    }

    private void placerMonstres(int largeurMax, int hauteurMax) {
        System.out.println("--- PLACEMENT DES MONSTRES ---");
        for (int m=0; m<ListeEntites.getNombreMonstres(); m++) {
            Monstre monstre = ListeEntites.getMonstre(m);
            System.out.println("Entrez le nombre à placer de "+monstre.getNom());
            int nombre = scanner.nextInt();

            for (int n=1; n<=nombre; n++) {
                System.out.println(MAITRE.afficheDonjon());
                System.out.println("Entrez les coordonées du "+monstre.getNom()+" numéro "+n);
                Position pos = demandeCoordonnees(largeurMax,hauteurMax);
                MAITRE.placerMonstre(m,n,pos.x,pos.y);
            }
        }
    }

    private void placerEquipements(int largeurMax, int hauteurMax) {
        System.out.println("--- PLACEMENT DES ÉQUIPEMENTS ---");
        System.out.println("Entrez le nombre d'équipements à placer : ");
        int nombre = scanner.nextInt();
        String[] nomEquip = new String[] {"cotte de maille", "épée longue", "arbalète légère", "armure d'écailles", "masse d'arme", "bâton", "fronde", "rapière", "arc court"};

        for (int n=0; n<nombre; n++) {
            for (int e=0; e<nomEquip.length; e++) {
                System.out.println("["+e+"] "+ListeEntites.getEquipement(nomEquip[e]).getNom());
            }
            System.out.println("\nEntrez le numéro de l'équipement à placer : ");
            int num = scanner.nextInt();

            System.out.println(MAITRE.afficheDonjon());
            System.out.println("Entrez les coordonées du "+ListeEntites.getEquipement(nomEquip[num]).getNom());
            Position pos = demandeCoordonnees(largeurMax,hauteurMax);
            MAITRE.placerEquipement(ListeEntites.getEquipement(nomEquip[num]),pos.x,pos.y);
        }
    }

    public void equiperJoueurs() {
        System.out.println("--- ÉQUIPEMENT DES JOUEURS ---");
        for (int i=0; i<ListeEntites.getNombreJoueurs(); i++) {
            for (int a=0; a<2; a++) {
                System.out.println(ListeEntites.getJoueur(i).afficherJoueur());
                System.out.println("Entrez l'indice d'un équipement à équiper : ");
                int ind = scanner.nextInt();
                ListeEntites.getJoueur(i).equiperEquipement(ind);
                System.out.println(ListeEntites.getJoueur(i).afficherJoueur());
            }
        }
    }


}
