package jeu;

import java.util.Random;

public class De {
    private static Random random = new Random();

    public static int lancer(int faces, int nombre) {
        int somme = 0;
        for (int i=0; i<nombre; i++) {
            somme+= random.nextInt(1,faces+1);
        }
        return somme;
    }

    public static int lancer(int faces) {
        return lancer(faces, 1);
    }
}
