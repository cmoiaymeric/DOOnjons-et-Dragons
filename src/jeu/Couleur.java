package jeu;

public class Couleur {
    private static final String _reset = "\033[0m";

    private static final String _rouge = "\033[0;31m";

    public static String rouge(String txt) {
        return _rouge+txt+_reset;
    }
}
