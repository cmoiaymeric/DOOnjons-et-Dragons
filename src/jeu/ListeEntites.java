package jeu;

import jeu.entites.equipements.*;
import jeu.entites.personnages.Joueur;
import jeu.entites.personnages.Monstre;

import java.util.*;

public class ListeEntites {
    private static List<Joueur> _joueurs = new ArrayList<>();
    private static List<Monstre> _monstres = new ArrayList<>();

    private static Map<String,Equipement> _equipements = new HashMap<>() {{
        put("cotte de maille",new ArmureLourde("Cotte de maille", 11));
        put("épée longue",new ArmeLourde("Épée longue", 8,1));
        put("arbalète légère",new ArmeDistance("Arbalète légère",8,1,16));
        put("armure d'écailles",new ArmureLegere("Armure d'écailles",9));
        put("masse d'arme",new ArmeLegere("Masse d'arme",6,1));
        put("bâton",new ArmeLegere("Bâton", 6,1));
        put("fronde",new ArmeDistance("Fronde",4,1,6));
        put("rapière",new ArmeLourde("Rapière", 8,1));
        put("arc court",new ArmeDistance("Arc court",6,1,16));
        put("épée à deux mains", new ArmeLourde("Épée à deux mains", 6,2));
    }};

    private static HashSet<String> _equipementNoms = new HashSet<>() {{
        add("cotte de maille");
        add("épée longue");
        add("arbalète légère");
        add("armure d'écailles");
        add("masse d'arme");
        add("bâton");
        add("fronde");
        add("rapière");
        add("arc court");
        add("épée à deux mains");
    }};

    public static Equipement getEquipement(String nom) {
        return _equipements.get(nom);
    }
    public static Equipement getEquipement(int indice) { return _equipements.get(indice);}

    public static void ajouteJoueur(Joueur joueur) {
        _joueurs.add(joueur);
    }
    public static void ajouteMonstre(Monstre monstre) {
        _monstres.add(monstre);
    }

    public static Joueur getJoueur(int indice) {
        return _joueurs.get(indice);
    }
    public static Monstre getMonstre(int indice) {
        return _monstres.get(indice);
    }

    public static int getNombreJoueurs() {return _joueurs.size();}
    public static int getNombreMonstres() {return _monstres.size();}
}
