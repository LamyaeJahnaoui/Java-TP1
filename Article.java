package com.panier;

public class Article {

	 private String nom;
	    private double prix;
	    
	    public Article(String n,double p) {
	   	     this.nom=n;
	   	     this.prix=p;
	    }
	    
	    @Override
	    public String toString() {
	        return "nom: " + this.nom + " | prix: " + this.prix;
	    }
	    
	    public double getPrix() {
	   	      return this.prix;
	    }
}
