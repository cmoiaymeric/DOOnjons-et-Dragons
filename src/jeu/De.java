package jeu;

import java.util.Random;

public class De {
    private int _faces;
    private int _nombre;
    private Random random = new Random();

    public De(int faces, int nombre) {
        _faces = faces;
        _nombre = nombre;
    }

    public De(int faces) {
        this(faces,1);
    }

    public int lancer() {
        int somme = 0;
        for (int i=0; i<_nombre; i++) {
            somme+= random.nextInt(1,_faces);
        }
        return somme;
    }
}
