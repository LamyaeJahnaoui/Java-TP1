package ex1;

public class Garage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Voiture v1=new Voiture("peugeot","208",2021);
        Voiture v2=new Voiture("volkswagen","golf",2019);
        v1.afficherDetaille();
        v2.setAnnee(2020);
        System.out.println(v2.getModele());
        v2.afficherDetaille();
	}
	


}
