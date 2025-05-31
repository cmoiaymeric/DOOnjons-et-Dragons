package jeu.sort;

import jeu.Position;
import jeu.entites.personnages.Joueur;

public class BoogieWoogie extends Sort{
    public BoogieWoogie() {
        super("Boogie Woogie");
    }

    // Méthode pour lancer le sort
    public void lancerSort(Joueur joueurSource, Joueur joueurCible) {
        // Logique du sort Boogie Woogie : le personnage détenteur du sort peut
        // choisir deux personnages (y compris lui-même), de deux monstres ou d'un personnage (y compris lui-même) et d'un monstre et échanger leur position dans le donjon.

        Position positionSource = joueurSource.getPosition();
        Position positionCible = joueurCible.getPosition();
        int xs = positionSource.x;
        int ys = positionSource.y;
        int xc = positionCible.x;
        int yc = positionCible.y;
        joueurSource.setPosition(xs,ys);
        joueurCible.setPosition(xc,yc);

    }
}
