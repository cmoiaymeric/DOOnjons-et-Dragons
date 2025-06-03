package jeu;

public class Couleur {
    private static final String _reset = "\033[0m";
    private static final String _resetFond = "\u001B[0m";

    private static final String _rouge = "\033[0;31m";
    private static final String _bleu = "\033[0;34m";
    private static final String _vert = "\033[0;32m";
    private static final String _jaune = "\033[0;33m";
    private static final String _fondBlanc = "\u001B[47m";

    public static String rouge(String txt) {
        return _rouge+txt+_reset;
    }
    public static String bleu(String txt) {
        return _bleu+txt+_reset;
    }
    public static String vert(String txt) {
        return _vert+txt+_reset;
    }
    public static String jaune(String txt) {return _jaune+txt+_reset;}
    public static String fondBlanc(String txt) {
        return _fondBlanc+txt+_resetFond;
    }
}
