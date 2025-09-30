package exo2;

public class Produit {
	private String nom;

	public Produit(String nom) {
		this.nom = nom;
	}
	
	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}
	
	public String toString() {
		return "nom produit : " + this.nom;
	}
	
	public boolean equals(Produit autrProduit) {
		return this.nom.equals(autrProduit.getNom());
	}
}
