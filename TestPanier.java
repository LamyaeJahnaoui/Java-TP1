package com.panier;

public class TestPanier {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 Article A1= new Article("choco",20);
         Article A2= new Article("eau",5);
         Article A3= new Article("cereale",50);
         
         System.out.println(A1);
         
         Panier p1=new Panier();
         p1.ajouterArt(A1);
         p1.ajouterArt(A2);
         p1.ajouterArt(A3);
         
         System.out.println("Totale:"+p1.calculerTot());
         p1.afficherPanier();

	}

}
