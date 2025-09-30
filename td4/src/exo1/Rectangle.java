package exo1;

public class Rectangle {
	private double longueur;
	private double largeur;
	
	double calculeAir() {
		return this.longueur * this.largeur;
	}
	
	double calculePerimetre() {
		return 2 * this.longueur + 2 * this.largeur;
	}
	
	boolean estCarre() {
		return this.longueur == this.largeur;
	}
	
	public void SetLongueur(double longueur) {
		this.longueur = longueur;
	}
	
	public double GetLongueur() {
		return this.longueur;
	}
	
	public void SetLargeur(double largeur) {
		this.largeur = largeur;
	}
	
	public double GetLargeur() {
		return this.largeur;
	}
}
