package exo2;

import java.util.ArrayList;

public class Exo2 {
	public static void main(String[] args) {
		Produit p1 = new Produit("Pomme");
        Produit p2 = new Produit("Banane");
        Produit p3 = new Produit("Orange");
        Produit p4 = new Produit("Poire");

        Panier produitsInterdit = new Panier();
        
        produitsInterdit.ajouterProduit(p1);
        produitsInterdit.ajouterProduit(p2);
        
        Produit[] panier = {p1,p2,p3,p4};
        Produit[] produitInterdit = {p1,p2};
       
        CombinaisonInterdite detecteur = new CombinaisonInterdite(produitInterdit);

        System.out.println(detecteur.detecte(panier));
	}
}
