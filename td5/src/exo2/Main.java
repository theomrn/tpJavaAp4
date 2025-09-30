package exo2;

public class Main {
	public static void main(String[] args) {
		Graine graine = new Graine();
		graine.setRaison(97);
        Hasheur hasher = new Hasheur();
        hasher.setGraine(graine);
        CompteBancaire compte = new CompteBancaire();
        compte.setNomProprietaire("theo m");
        compte.setNumeroComtpe(123456);
        compte.setHasher(hasher);
        compte.SetHash("monMotDePasse123");

        // Correct use
        System.out.println("\n--- Utilisation correcte (login -> actions -> logout) ---");
        compte.login("monMotDePasse123");   // should pass
        compte.afficherDetails();           // access after login
        compte.deposer(250.0);             
        compte.retirer(100.0);             
        compte.logOut();                    // logout

        // usage without login
        compte.afficherDetails();

        System.out.println("\n--- Utilisation malveillante (tentative sans login) ---");
        CompteBancaire compteMal = compte;  
        compteMal.afficherDetails();        // refuse
        compteMal.deposer(500.0);           // refuse
        compteMal.login("motDePasseIncorrect"); // should'nt work
        compteMal.afficherDetails();
	}
}
