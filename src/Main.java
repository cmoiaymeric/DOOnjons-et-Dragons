import jeu.*;


public class Main {
    public static void main(String args[]){

        clearConsole();

        MaitreAfficheur m = new MaitreAfficheur(new Maitre());
        m.creerJoueurs();
        clearConsole();
        m.creerDonjon();
        m.equiperJoueurs();
        m.defInitiative();
        m.jeu();

    }
    public static void clearConsole(){
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
