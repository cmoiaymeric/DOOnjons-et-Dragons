package jeu.sort;

import jeu.Position;
import jeu.entites.personnages.Joueur;
import jeu.entites.personnages.Personnage;

public class BoogieWoogie extends Sort{
    public BoogieWoogie() {
        super("Boogie Woogie",null);
    }

    @Override
    public String lancerSort(Personnage personnage, Personnage personnageCible, int resultatJet) {
        // Logique du sort Boogie Woogie : le personnage détenteur du sort peut
        // choisir deux personnages (y compris lui-même), de deux monstres ou d'un personnage (y compris lui-même) et d'un monstre et échanger leur position dans le donjon.

        Position positionSource = personnage.getPosition();
        Position positionCible = personnageCible.getPosition();

        int xs = positionSource.x;
        int ys = positionSource.y;
        int xc = positionCible.x;
        int yc = positionCible.y;

        personnage.setPosition(xc,yc);
        personnageCible.setPosition(xs,ys);
        return "Les positions de "+personnage.getNom()+" et "+personnageCible.getNom()+" ont été échangées";
    }
}
