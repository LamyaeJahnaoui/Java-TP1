package com.compteur;

public class TestCompteur {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Utilisateur u1=new Utilisateur("Ali");
        Utilisateur u2=new Utilisateur("Lamyae");
        Utilisateur u3=new Utilisateur("Souad");
        Utilisateur u4=new Utilisateur("Nizar");
        System.out.println("Nmbr total d'utilisateurs crees :" + Utilisateur.getCompteur());
        
	}
	

}
