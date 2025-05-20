package jeu;

import jeu.entites.equipements.*;
import jeu.entites.personnages.Joueur;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ListeEntites {
    private static HashMap<String,Equipement> _equipements = new HashMap<String,Equipement>(){{
        _equipements.put("cotte de maille",new ArmureLourde("Cotte de maille", 11));
        _equipements.put("épée longue",new ArmeLourde("Épée longue", 8,1));
        _equipements.put("arbalette légère",new ArmeDistance("Arbalète légère",8,1,16));
        _equipements.put("armure d'écailles",new ArmureLegere("Armure d'écailles",9));
        _equipements.put("masse d'arme",new ArmeLegere("Masse d'arme",6,1));
        _equipements.put("bâton",new ArmeLegere("Bâton", 6,1));
        _equipements.put("fronde",new ArmeDistance("Fronde",4,1,6));
        _equipements.put("rapière",new ArmeLourde("Rapière", 8,1));
        _equipements.put("arc court",new ArmeDistance("Arc court",6,1,16));
    }};

    public static Equipement getEquipement(String nom) {
        return _equipements.get(nom);
    }
}
