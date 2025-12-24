package com.panier;

public class Panier {
	
	 Article[] articles;
	    int nbrArt;
	    
	    public Panier() {
	  	      this.nbrArt=0;
	  	      articles=new Article[5];
	    }
	    
	    public void ajouterArt(Article art) {
	  	       if(nbrArt<articles.length) {
	  	    	        this.articles[this.nbrArt++]=art;
	  	       }
	  	       else {
	  	    	       System.out.println("le panier est plein");
	  	       }
	    }
	    
	    public double calculerTot() {
	  	      float s=0;
	  	      for(int i=0;i<this.nbrArt;i++) {
	  	        	   s+=this.articles[i].getPrix(); 
	  	      }
	  	      return s;
	    }
	    
	    public void afficherPanier() {
	  	        
	  	        for(int i=0;i<this.nbrArt;i++) {
	  	           	System.out.println(articles[i]);
	  	           	
	  	        }
	    }

}