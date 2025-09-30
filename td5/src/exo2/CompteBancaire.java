package exo2;

public class CompteBancaire {
	private String nomProprietaire;
	private int numeroCompte;
	private double montant = 0;
	private boolean estVerouille = true;
	private int hashMotDePase;
	private Hasheur hash;
	
	public String getNomProprietaire() {
		return this.nomProprietaire;
	}
	
	public void setNomProprietaire(String nomProprietaire) {
		this.nomProprietaire = nomProprietaire;
	}
	
	public int getNumeroCompte() {
		return numeroCompte;
	}
	
	public void setNumeroComtpe(int numeroCompte) {
		this.numeroCompte = numeroCompte;
	}
	
	public double getMontant() {
		return this.montant;
	}
	
	public int getHashMotDePasse() {
		return this.hashMotDePase;
	}
	
	public void SetHash(String motDePasse) {
		// not good thing to do but we don't know constructors to set it only once
		this.hashMotDePase = hash.hash(motDePasse);
	}
	
	public void login(String motDePasse) {
		if (hashMotDePase == hash.hash(motDePasse)) {
			this.estVerouille = false;
		}
	}
	
	public void logOut() {
		this.estVerouille = true;
	}
	
	public void deposer(double argent) {
		if (!estVerouille) {
			this.montant += argent;
		}
		else {
			System.out.println("Le compte est verouillé");
		}
	}
	
	public void retirer(double argent) {
		if (!estVerouille) {
			this.montant -= argent;
		}
		else {
			System.out.println("Le compte est verouillé");
		}
	}
	
	public void afficherDetails() {
		if (!estVerouille) {
			System.out.println("compte de : " + nomProprietaire);
			System.out.println("numéro : " + numeroCompte);
			System.out.println("solde " + montant);
		}
		else {
			System.out.println("Le compte est verouillé");
		}
	}
	
	public void setHasher(Hasheur hash) {
		this.hash = hash;
	}
}
