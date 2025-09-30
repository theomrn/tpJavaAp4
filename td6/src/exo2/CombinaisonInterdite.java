package exo2;

public class CombinaisonInterdite {
	Produit[] listeProduitInterdit;
	
	public Produit[] getListeProduitInterdit() {
		return listeProduitInterdit;
	}

	public void setListeProduitInterdit(Produit[] listeProduitInterdit) {
		this.listeProduitInterdit = listeProduitInterdit;
	}

	public CombinaisonInterdite(Produit[] listeProduitInterdit) {
		this.listeProduitInterdit = listeProduitInterdit;
	}
	
	public boolean detecte(Produit[] listeDeProduits) {
		for (Produit produitListe : listeDeProduits) {
			boolean trouve = false;
			for (Produit produitInterdit : this.listeProduitInterdit) {
				if (produitListe.equals(produitInterdit)) {
					trouve = true;
					break;
				}
			}
			
			if (!trouve) {
				return false;
			}
		}
		return true;
	}
}
