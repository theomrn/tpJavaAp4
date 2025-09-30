package exo2;

import java.util.Scanner;

public class exo2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la difficulté du test (nombre entre 1 et 20) : ");
        int difficulte = sc.nextInt();

        De de = new De();
        de.setNombreDeFace(20);

        Test test = new Test();
        test.setAptitude("dextérité");
        test.setDifficulte(difficulte);

        boolean reessayer;
        do {
            // Lancer le test
            test.passe(de);

            // Demande si l'utilisateur veut relancer
            System.out.print("Voulez-vous relancer le test ? (o/n) : ");
            String choix = sc.next();
            reessayer = choix.equalsIgnoreCase("o");

        } while (reessayer);

        System.out.println("Fin de la partie.");
	}
}
