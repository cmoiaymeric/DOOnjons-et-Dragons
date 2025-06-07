package jeu;

import jeu.entites.EnumEntites;
import jeu.entites.equipements.EnumEquipements;
import jeu.entites.personnages.Personnage;
import jeu.sort.Sort;

import java.util.Scanner;

import java.util.Random;

public class MaitreAfficheur {
    private Maitre MAITRE;
    private Scanner scanner;
    private Random rand = new Random();
    public MaitreAfficheur(Maitre maitre) {
        scanner = new Scanner(System.in);
        MAITRE = maitre;
    }

    private Position demandeCoordonnees(int largeurMax, int hauteurMax) {
        boolean valide = false;
        Position pos = new Position(-1,-1);
        while (!valide) {
            String input = scanner.nextLine();
            //input = input.replaceAll("\\s+","");
            pos = new Position(input);
            if ((pos.x > 0 && pos.x <= largeurMax) && (pos.y > 0 && pos.y <= hauteurMax) && !MAITRE.caseOccupee(pos.x,pos.y)) {
                valide = true;
            }
            else{
                System.out.println(Couleur.rouge("Coordonnées invalides"));
            }
        }
        return pos;
    }
    private int demandeEntierEntre(int min, int max) {
        while(true) {
            if (scanner.hasNextInt()) {
                int e = scanner.nextInt();
                if (min<=e && e<=max) {
                    scanner.nextLine();
                    return e;
                }
            }
            scanner.nextLine();
            System.out.println(Couleur.rouge("Entrée invalide"));
        }
    }

    private String demandeString() {
        while (true) {
            String input = scanner.next();
            scanner.nextLine();
            if (input.length()>0) {
                return input;
            }
            System.out.println(Couleur.rouge("Chaine vide, réessayez"));
        }
    }

    private void creerJoueurs() {
        System.out.println("\n--- CRÉATION DES JOUEURS ---\n");
        System.out.println("Nombre de joueurs à créer : ");
        int nbJoueur = demandeEntierEntre(1,10);

        for (int i=0; i<nbJoueur; i++) {
            System.out.println("Joueur "+(i+1)+", choisissez un nom : ");
            String nom = demandeString();

            System.out.println("Choisissez une race parmi la liste suivante :  1. Humain  2. Nain  3. Elfe  4. Halfelin");
            System.out.print("Votre choix : ");
            int race = demandeEntierEntre(0,4);

            System.out.println("Choisissez une classe parmi les suivantes :  1. Guerrier  2. Clerc  3. Magicien  4. Roublard");
            System.out.print("Votre choix : ");
            int classe = demandeEntierEntre(0,4);


            System.out.println("Lancez un 4d4 pour la force : ");
            scanner.nextLine();
            int force = De.lancer(4,4);
            System.out.println(Couleur.vert("Vous avez fait " + force));

            System.out.println("Lancez un 4d4 pour la dextérité : ");
            scanner.nextLine();
            int dexterite = De.lancer(4,4);
            System.out.println(Couleur.vert("Vous avez fait " + dexterite));

            System.out.println("Lancez un 4d4 poour la vitesse : ");
            scanner.nextLine();
            int vitesse = De.lancer(4,4);
            System.out.println(Couleur.vert("Vous avez fait " + vitesse));

            System.out.println("Lancez un 4d4 pour l'initiative : ");
            scanner.nextLine();
            int initiative = De.lancer(4,4);
            System.out.println(Couleur.vert("Vous avez fait " + initiative));

            MAITRE.creerJoueur(nom,classe,race,force+3,dexterite+3,vitesse+3,initiative+3);
            System.out.println("\n"+MAITRE.afficherJoueur(i)+"\n");
        }
    }

    private void creerDonjon() {
        System.out.println("\n--- CRÉATION D'UN DONJON ---\n");
        System.out.println("Choisissez une méthode de création :");
        System.out.println("[1] Génération manuelle\n[2] Génération par défaut");
        int choix = demandeEntierEntre(1,2);
        if (choix==1) {
            System.out.println("Entrez le nom du donjon : ");
            String nomDonjon = demandeString();

            System.out.println("Entrez la largeur du donjon (entre 15 et 25) : ");
            int largeur = demandeEntierEntre(15, 25);

            System.out.println("Entrez la hauteur du donjon (entre 15 et 25) : ");
            int hauteur = demandeEntierEntre(15, 25);

            MAITRE.initialiseDonjon(nomDonjon, largeur, hauteur);
            placerObstables(largeur, hauteur);
            creerMonstres();
            placerJoueurs(largeur, hauteur);
            placerMonstres(largeur, hauteur);
            placerEquipements(largeur, hauteur);
        }
        else {
            MAITRE.genererDonjonAuto(rand.nextInt(1,16));
        }
        System.out.println(MAITRE.afficheDonjon());
    }

    private void creerMonstres() {
        MAITRE.reinitialiserMonstres();
        System.out.println("\n--- CRÉATION DES MONSTRES ---\n");
        System.out.println("Entrez le nombre de monstres à créer");
        int nbMonstre = demandeEntierEntre(0,20);

        for (int i=1; i<=nbMonstre; i++) {
            System.out.println("Entrez un nom d'espèce pour votre monstre "+i);
            String nom = scanner.nextLine();

            System.out.println("Entrez la portée de ses attaques (1 pour du corps à corps)");
            int portee = demandeEntierEntre(0,1000);
            System.out.println("Entrez les dégats du monstres");
            int degats = demandeEntierEntre(0,1000);
            System.out.println("Entrez la classe d'armure du monstre");
            int armure = demandeEntierEntre(0,1000);
            System.out.println("Entrez les pv du monstre");
            int pv = demandeEntierEntre(0,1000);
            System.out.println("Entrez la force du monstre");
            int force = demandeEntierEntre(0,1000);
            System.out.println("Entrez la dexterité du monstre");
            int dexterite = demandeEntierEntre(0,1000);
            System.out.println("Entrez la vitesse du monstre");
            int vitesse = demandeEntierEntre(0,1000);
            System.out.println("Entrez l'inititative du monstre");
            int initiative = demandeEntierEntre(0,1000);

            System.out.println("Entrez le nombre de " + nom + " à créer : ");
            int nombre = demandeEntierEntre(1,20);

            for (int n=1; n<=nombre; n++) {
                MAITRE.creerMonstre(nom, n, degats, portee, armure, pv, force, dexterite, vitesse, initiative);
            }
            System.out.println(MAITRE.getMonstre(i-1).afficher());
        }
    }

    private void placerObstables(int largeurMax, int hauteurMax){

        System.out.println("\n--- PLACEMENT DES OBSTACLES ---\n");

        boolean stopPlacer = false;
        while (!stopPlacer) {

            System.out.println(MAITRE.afficheDonjon());
            System.out.println("Taper \"end\" pour arrêter de placer des obstacles");
            System.out.println("Pour placer un obstacle entrez le couple lettre, chiffre (ex: A1) : ");
            String Obstacle = scanner.nextLine();;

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
                        System.out.println(Couleur.rouge("Coordonnés invalides"));
                    }
                } else {
                    System.out.println(Couleur.rouge("Cordonnées invalides"));
                }
            }
        }
        System.out.println(MAITRE.afficheDonjon());
    }

    private void placerJoueurs(int largeurMax, int hauteurMax) {
        System.out.println("--- PLACEMENT DES JOUEURS ---");

        for (int i=0; i<MAITRE.getNombreJoueurs(); i++) {
            System.out.println(MAITRE.afficheDonjon());
            System.out.println("Entrez les coordonnées (du type <A1>) pour ce joueur : ");
            System.out.println(MAITRE.getJoueur(i));
            Position pos = demandeCoordonnees(largeurMax, hauteurMax);
            MAITRE.placerJoueur(i,pos.x,pos.y);
        }
    }

    private void placerMonstres(int largeurMax, int hauteurMax) {
        System.out.println("--- PLACEMENT DES MONSTRES ---");
        for (int m=0; m<MAITRE.getNombreMonstres(); m++) {
            System.out.println(MAITRE.afficheDonjon());
            System.out.println("Entrez les coordonées du "+MAITRE.getMonstre(m).getNom());
            Position pos = demandeCoordonnees(largeurMax,hauteurMax);
            MAITRE.placerMonstre(m,pos.x,pos.y);
        }
    }

    private void placerEquipements(int largeurMax, int hauteurMax) {
        System.out.println("--- PLACEMENT DES ÉQUIPEMENTS ---");
        System.out.println("Entrez le nombre d'équipements à placer : ");
        int nombre = demandeEntierEntre(0,100);

        for (int n=0; n<nombre; n++) {
            for (int e=0; e<EnumEquipements.values().length; e++) {
                System.out.println("["+e+"] "+EnumEquipements.values()[e].getEquipement().getNom());
            }
            System.out.println("\nEntrez le numéro de l'équipement à placer : ");
            int num = demandeEntierEntre(0,EnumEquipements.values().length-1);

            System.out.println(MAITRE.afficheDonjon());
            System.out.println("Entrez les coordonées du "+EnumEquipements.values()[num].getEquipement().getNom());
            Position pos = demandeCoordonnees(largeurMax,hauteurMax);
            MAITRE.placerEquipement(EnumEquipements.values()[num].getEquipement(),pos.x,pos.y);
        }
    }

    private void equiperJoueurs() {
        System.out.println("--- ÉQUIPEMENT DES JOUEURS ---");
        for (int i=0; i<MAITRE.getNombreJoueurs(); i++) {
            for (int a=0; a<2; a++) {
                System.out.println(MAITRE.getJoueur(i).afficher());
                System.out.println("Entrez l'indice d'un équipement à équiper : ");
                int ind = demandeEntierEntre(0,20);
                MAITRE.equipeJoueur(i,ind);
            }
        }
    }

    private void defInitiative() {
        MAITRE.reinitialiserOrdre();
        System.out.println("\n--- LANCER DES DÉS D'INITIATIVE ---");
        for (int i=0; i<MAITRE.getNombreJoueurs(); i++) {
            System.out.println("Lancez un dé pour l'initiative de "+MAITRE.getJoueur(i).getNom());
            scanner.nextLine();
            int initiative = De.lancer(20);
            System.out.println(Couleur.vert("Vous avez fait "+initiative));
            MAITRE.defInitiativePersonnage(MAITRE.getJoueur(i),initiative);
        }
        for (int i=0; i<MAITRE.getNombreMonstres(); i++) {
            System.out.println("Lancez un dé pour l'initiative de "+MAITRE.getMonstre(i).getNom());
            scanner.nextLine();
            int initiative = De.lancer(20);
            System.out.println(Couleur.vert("Vous avez fait "+initiative));
            MAITRE.defInitiativePersonnage(MAITRE.getMonstre(i),initiative);
        }
    }

    private boolean deplacerPersonnage(int indicePersonnage, String param) {
        Position pos = new Position(param);
        if (MAITRE.caseBloquee(pos.x, pos.y)) {
            System.out.println(Couleur.rouge("Déplacement impossible, case occupée"));
            return false;
        }
        else if(!MAITRE.deplacerPersonnage(indicePersonnage, pos.x, pos.y)){
            System.out.println(Couleur.rouge("Déplacement impossible, trop loin"));
            return false;
        }
        else {
            System.out.println(MAITRE.getPersonnageParOrdre(indicePersonnage).getNom()+" se déplace en "+pos);
            return true;
        }
    }
    private boolean attaquerPersonnage(int indiceAttaquant, String param) {
        Position pos = new Position(param);
        if (MAITRE.getPersonnageParOrdre(indiceAttaquant).aPorteeDAttaque(pos)) {
            Personnage cible = MAITRE.getPersonnageParPosition(pos);
            if (cible != null) {
                System.out.println("Lancez 1d20 pour votre attaque : ");
                scanner.nextLine();
                int att = De.lancer(20);
                System.out.println(Couleur.vert("Vous avez fait "+att));
                System.out.println("Votre attaque est donc de "+(att+MAITRE.getPersonnageParOrdre(indiceAttaquant).getPuissance()) );
                if (MAITRE.getPersonnageParOrdre(indiceAttaquant).perceArmure(cible,att)) {
                    System.out.println(Couleur.vert("Votre attaque perce l'armure de "+cible.getNom()+" (armure:"+cible.getArmure()+")"));
                    int facesDe = (MAITRE.getPersonnageParOrdre(indiceAttaquant)).getFacesDe();
                    int nombreDe = (MAITRE.getPersonnageParOrdre(indiceAttaquant)).getNombreDe();
                    System.out.println("Lancez "+nombreDe+"d"+facesDe+" pour infliger des dégats : ");
                    scanner.nextLine();
                    int degats = De.lancer(facesDe,nombreDe);
                    degats = MAITRE.attaquePersonnage(indiceAttaquant,cible,degats);
                    System.out.println(Couleur.vert(cible.getNom()+" subit "+degats+" dégats ! Il lui reste "+cible.getPv()+" PV"));
                }
                else {
                    System.out.println("Votre attaque ne perce pas l'armure de "+cible.getNom()+" (armure:"+cible.getArmure()+")");
                }
                return true;
            }
            else {
                System.out.println(Couleur.rouge("Il n'y a pas de personnage à cette position"));
            }
        }
        else {
            System.out.println(Couleur.rouge("Vous n'êtes pas à portée d'attaque"));
        }
        return false;
    }
    private boolean ramasserEquipements(int indiceJoueur) {
        Position pos = MAITRE.getJoueur(indiceJoueur).getPosition();
        boolean auMoinsUn = false;
        for (int i=0; i<MAITRE.nombreEquipementSurCase(pos.x, pos.y); i++) {
            System.out.println("Vous ramassez : "+MAITRE.getEquipementSurCase(i, pos.x, pos.y).getNom());
            MAITRE.ramasser(indiceJoueur,MAITRE.getEquipementSurCase(i,pos.x,pos.y));
            auMoinsUn = true;
        }
        if (!auMoinsUn) {
            System.out.println(Couleur.rouge("Il n'y avait pas d'équipement sur cette case..."));
        }
        return auMoinsUn;
    }

    private boolean equiperJoueur(int indiceJoueur, String param) {
        try {
            int num = Integer.parseInt(param);
            MAITRE.equipeJoueur(indiceJoueur,num);
            return true;
        } catch (Exception e) {
            System.out.println(Couleur.rouge(param+" n'est pas un numéro d'équipement valide"));
            return false;
        }
    }

    private boolean lancerSort(int indiceJoueur, String param) {
        Position posCible = new Position(param);
        if (MAITRE.nombreEntiteSurCase(EnumEntites.JOUEUR, posCible.x, posCible.y)>0 || MAITRE.nombreEntiteSurCase(EnumEntites.MONSTRE, posCible.x, posCible.y)>0) {
            if (MAITRE.getPersonnageParOrdre(indiceJoueur).getNombreSorts() > 0) {
                System.out.println("Entrez le numéro du sort à utiliser : ");
                for (int i = 0; i < MAITRE.getPersonnageParOrdre(indiceJoueur).getNombreSorts(); i++) {
                    System.out.println("[" + (i + 1) + "] " + MAITRE.getPersonnageParOrdre(indiceJoueur).getSort(i).getNom());
                }
                int num = demandeEntierEntre(1, MAITRE.getPersonnageParOrdre(indiceJoueur).getNombreSorts()) - 1;
                Sort sort = MAITRE.getPersonnageParOrdre(indiceJoueur).getSort(num);
                Personnage cible = MAITRE.getPersonnageParPosition(posCible);
                Integer faces = MAITRE.getPersonnageParOrdre(indiceJoueur).getSort(num).getFacesDe();
                int res = 0;
                if (faces == null) {
                    res = 0;
                }
                else if (faces == 0) {
                    System.out.println(sort.getIndication());
                    res = demandeEntierEntre(1, 10);
                } else if (faces > 0) {
                    System.out.println("Lancez 1d" + faces + " : ");
                    scanner.nextLine();
                    res = De.lancer(faces);
                    System.out.println(Couleur.vert("Vous avez fait " + res));
                }
                System.out.println(MAITRE.getPersonnageParOrdre(indiceJoueur).lancerSort(num, cible, res));
                return true;
            }
            else {
                System.out.println(Couleur.rouge("Ce personnage ne possède pas de sorts"));
            }
        }
        else {
            System.out.println(Couleur.rouge("Il n'y a pas de joueur à cette position"));
        }
        return false;
    }


    private void tourJoueur(int indicePersonnage, int nbAction) {
        System.out.println(MAITRE.getPersonnageParOrdre(indicePersonnage).afficher());
        System.out.println(MAITRE.getPersonnageParOrdre(indicePersonnage).getNom() + " il vous reste " + nbAction + " actions, que souhaitez vous faire ?");
        System.out.println("commenter (com <txt>)");
        System.out.println("attaquer (att <Case>)");
        System.out.println("deplacer (dep <Case>)");
        System.out.println("ramasser (ram <txt aléatoire>)");
        System.out.println("equiper (equ <numero equipement>");
        System.out.println("lancer un sort (sor <Case>)");

        boolean valide = false;
        while(!valide) {
            try {
                String input = scanner.nextLine().trim();
                int firstSpace = input.indexOf(" ");
                if (firstSpace == -1) {
                    throw new IllegalArgumentException("Commande incomplète");
                }
                String cmd = input.substring(0, firstSpace);
                String param = input.substring(firstSpace + 1).trim();
                switch (cmd) {
                    case ("com") : { System.out.println(MAITRE.getPersonnageParOrdre(indicePersonnage).getNom()+" : "+param); valide=true; break;}
                    case ("dep") : { valide = deplacerPersonnage(indicePersonnage,param); break;}
                    case ("att") : { valide = attaquerPersonnage(indicePersonnage,param); break;}
                    case ("ram") : { valide = ramasserEquipements(indicePersonnage); break;}
                    case ("equ") : { valide = equiperJoueur(indicePersonnage,param); break;}
                    case ("sor") : { valide = lancerSort(indicePersonnage,param); break;}
                    default: {break;}
                }
            }
            catch (Exception ex) {
                System.out.println(Couleur.rouge("Problème de commande"));
            }
            finally {
                if (!valide) {
                    System.out.println(Couleur.rouge("Action impossible"));
                }
            }
        }
    }
    private void tourMonstre(int indicePersonnage, int nbAction) {
        System.out.println((MAITRE.getPersonnageParOrdre(indicePersonnage)).afficher());
        System.out.println(MAITRE.getPersonnageParOrdre(indicePersonnage).getNom() + " il vous reste " + nbAction + " actions, que souhaitez vous faire ?");
        System.out.println("attaquer (att <Case>)");
        System.out.println("deplacer (dep <Case>)");

        boolean valide = false;
        while(!valide) {
            try {
                String input = scanner.nextLine().trim();
                int firstSpace = input.indexOf(" ");
                if (firstSpace == -1) {
                    throw new IllegalArgumentException("Commande incomplète");
                }
                String cmd = input.substring(0, firstSpace);
                String param = input.substring(firstSpace + 1).trim();
                switch (cmd) {
                    case ("dep") : { valide = deplacerPersonnage(indicePersonnage,param); break;}
                    case ("att") : { valide = attaquerPersonnage(indicePersonnage,param); break;}
                    default: {break;}
                }
            }
            catch (Exception ex) {
                System.out.println(Couleur.rouge("Problème de commande"));
            }
            finally {
                if (!valide) {
                    System.out.println(Couleur.rouge("Action impossible"));
                }
            }

        }
    }

    private void tourPersonnnage(int indicePersonnage, int tour) {
        for (int nbAction=3; nbAction>0; nbAction--) {
            System.out.println("Tour "+tour+" :\n");
            for (int i = 0; i < MAITRE.getNombrePersonnages(); i++) {
                if (i == indicePersonnage) {
                    System.out.println("-> " + MAITRE.getPersonnageParOrdre(i).getPseudo() + Couleur.jaune(" " + MAITRE.getPersonnageParOrdre(i)));
                } else {
                    System.out.println("   " + MAITRE.getPersonnageParOrdre(i).getPseudo() + " " + MAITRE.getPersonnageParOrdre(i));
                }
            }
            System.out.println("\n" + MAITRE.afficheDonjon());

            if (MAITRE.getPersonnageParOrdre(indicePersonnage).getTypeEntite() == EnumEntites.JOUEUR) {
                tourJoueur(indicePersonnage,nbAction);
            }
            else if (MAITRE.getPersonnageParOrdre(indicePersonnage).getTypeEntite() == EnumEntites.MONSTRE) {
                tourMonstre(indicePersonnage,nbAction);
            }
            System.out.println("Terminer l'action : ");
            scanner.nextLine();
        }
    }

    private void tourMaitre() {
        System.out.println("\n--- Tour de Maître ---\n");
        System.out.println("Maître, que voulez vous faire ?");

        System.out.println("Déplacer un personnage (dep <CasePerso>)");
        System.out.println("Infliger des dégats à un personnage (att <Case>)");
        System.out.println("Placer un obstacle (obs <Case>)");
        System.out.println("Commenter (com <txt>)");
        boolean valide = false;
        while(!valide) {
            try {
                String input = scanner.nextLine().trim();
                int firstSpace = input.indexOf(" ");
                if (firstSpace == -1) {
                    throw new IllegalArgumentException("Commande incomplète");
                }
                String cmd = input.substring(0, firstSpace);
                String param = input.substring(firstSpace + 1).trim();
                switch (cmd) {
                    case ("dep") : {
                        Position pos = new Position(param);
                        if (MAITRE.nombreEntiteSurCase(EnumEntites.MONSTRE, pos.x, pos.y)>0 || MAITRE.nombreEntiteSurCase(EnumEntites.JOUEUR, pos.x, pos.y)>0) {
                            System.out.println("Entrez les coordonnées destinations : ");
                            Position cible = demandeCoordonnees(MAITRE.getLargeurDonjon(), MAITRE.getHauteurDonjon());
                            MAITRE.getPersonnageParPosition(pos).setPosition(cible);
                            valide = true;
                        }
                        else {
                            System.out.println(Couleur.rouge("Pas de personnage sur cette Case"));
                        }
                        break;
                    }
                    case ("att") : {
                        Position posCible = new Position(param);
                        if (MAITRE.nombreEntiteSurCase(EnumEntites.MONSTRE, posCible.x, posCible.y)>0 || MAITRE.nombreEntiteSurCase(EnumEntites.JOUEUR, posCible.x, posCible.y)>0) {
                            Personnage cible = MAITRE.getPersonnageParPosition(posCible);
                            System.out.println("Entrez le nombre de faces du dé à lancer : ");
                            int facesDe = demandeEntierEntre(2, 100);
                            System.out.println("Entrez le nombre de dés à lancer : ");
                            int nombreDe = demandeEntierEntre(1, 100);
                            System.out.println("Lancez " + nombreDe + "d" + facesDe + " pour infliger des dégats : ");
                            scanner.nextLine();
                            int degats = De.lancer(facesDe, nombreDe);
                            degats = MAITRE.attaquePersonnage(0,cible,degats);
                            System.out.println(Couleur.vert(cible.getNom() + " subit " + degats + " dégats ! Il lui reste " + cible.getPv() + " PV"));
                            valide = true;
                        }
                        else {
                            System.out.println(Couleur.rouge("Pas de personnage sur cette Case"));
                        }
                        break;
                    }
                    case ("obs") : {
                        Position pos = new Position(param);
                        if (!MAITRE.caseOccupee(pos.x, pos.y)) {
                            MAITRE.placerObstacle(pos.x, pos.y);
                            valide=true;
                        }
                        else {
                            System.out.println(Couleur.rouge("Position déjà occupée"));
                        }
                        break;
                    }
                    case ("com") : {
                        System.out.println("Maître : <<"+param+">>");
                        valide=true;
                    }

                    default: {break;}
                }
            }
            catch (Exception ex) {
                System.out.println(Couleur.rouge("Problème de commande"));
            }
            finally {
                if (!valide) {
                    System.out.println(Couleur.rouge("Action impossible"));
                }
            }
        }
        System.out.println("Terminer l'action : ");
        scanner.nextLine();
    }

    public void jeu() {
        System.out.println("*".repeat(40));
        System.out.println("\n\t\t DOOJONS ET DRAGONS\n");
        System.out.println("*".repeat(40));

        creerJoueurs();

        boolean gameover = false;
        for (int dj=1; dj<=3 && !gameover; dj++) {
            boolean donjonGagne =  false;
            System.out.println(Couleur.jaune("\t----- DONJON "+dj+" -----"));
            MAITRE.setJoueursPvMax();
            creerDonjon();
            equiperJoueurs();
            defInitiative();
            int tour = 0;
            while (!gameover && !donjonGagne) {
                tour++;
                for (int p = 0; p < MAITRE.getNombrePersonnages() && !gameover && !donjonGagne; p++) {
                    if (MAITRE.getPersonnageParOrdre(p).getPv() > 0) {

                        tourPersonnnage(p,tour);
                        tourMaitre();

                        if (MAITRE.unJoueurMort() != null) {
                            gameover = true;
                            System.out.println("\n" + Couleur.rouge("GAME OVER : " + MAITRE.unJoueurMort().getNom() + " est mort !"));
                        } else if (MAITRE.tousMonstresMorts()) {
                            donjonGagne = true;
                            System.out.println("\n" + Couleur.jaune("Tous les monstres ont été vaincus !\n"));
                        }
                    }
                }
            }

        }

    }


}
