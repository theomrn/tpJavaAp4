package exo2;

import exo1.Jeton;
import exo1.StringEnJetons;

public class InterpreteurOutilDeScan {
	Panier panier;
	
	public InterpreteurOutilDeScan(Panier panier) {
		this.panier = panier;
	}
	
	public void interpreter(String stringListeProduit) {
		StringEnJetons tokenizer = new StringEnJetons(stringListeProduit);
		Jeton jeton;
        while ((jeton = tokenizer.prochainJeton()) != null) {
            panier.ajouterProduit(new Produit(jeton.getContent()));
        }
	}

}
