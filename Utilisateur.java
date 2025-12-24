package com.compteur;

public class Utilisateur {
	
	    private String nom;
	    private static int compteur=0;
	    
	    public Utilisateur(String nom) {
	   	      this.nom=nom;
	   	      compteur++;
	    }
	    
	    public static int getCompteur() {
	   	      return compteur;
	    }

}
