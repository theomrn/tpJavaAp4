package exo2;

import java.util.ArrayList;

public class Panier {
	ArrayList<Produit> liste = new ArrayList<>();
	
	public Panier() {
		
	}
	
	public void ajouterProduit(Produit nouveauProduit) {
		liste.add(nouveauProduit);
	}
	
	public ArrayList<Produit> getProduits(){
		return this.liste;
	}
}
