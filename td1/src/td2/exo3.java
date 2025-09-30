package td2;

import java.util.Scanner;

public class exo3 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Donnez la difficulté du test de dextérité (entre 1 et 20) : ");
		int dexterityTest = scanner.nextInt();
		
		while (!(dexterityTest >= 0 && dexterityTest <=20)) {
			System.out.println("Donnez la difficulté du test de dextérité (entre 1 et 20) : ");
			dexterityTest = scanner.nextInt();
		}
		String answer = "oui";
		int result;
		
		while (answer.equals("oui")) {
			result = (int)Math.random() * 20;
			System.out.println("Vous avez obtenu " + result);
			String answer = "";
			System.out.println("Voulez vous relancer ?");
			answer = scanner.nextLine();
		}
		
		if (result == 1) {
			System.out.println("Échec criHque ! Un dragon passe par là et vous rôHt sur\n"
					+ "place, vous et vos compagnons");
		}
		else if (result == 20) {
			System.out.println("Réussite épique ! Vous trouvez au milieu du pont un\n"
					+ "squele6e avec une épée en or ");
		}
		else if (result > dexterityTest) {
			System.out.println("Vous traversez sans\n"
					+ "encombre");
		}
		else {
			System.out.println("Vous tombez. Faites un jet de sauvegarde.");
		}
	
	}
}
