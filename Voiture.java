package ex1;

public class Voiture {
	
	private String marque;
    private String modele;
    private int annee;
    
    public Voiture(String mar,String mod,int ann) {
  	         this.marque=mar;
  	         this.modele=mod;
  	         this.annee=ann;
    }
    
    public void afficherDetaille() {
  	         System.out.println("Voiture:"+this.marque+"+ "+this.modele+","+"annee:"+this.annee);
    }
    
    public void setAnnee(int ann) {
  	        this.annee=ann;
    }
    
    public String getModele() {
  	       return this.modele;
    }

}
