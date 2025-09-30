package exo1;

import java.util.Scanner;

public class exo1Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

        System.out.println("Entrez une phrase à découper en jetons : ");
        String texte = scanner.nextLine();

        StringEnJetons test = new StringEnJetons(texte);

        System.out.println("Découpage en jetons :");
        Jeton jeton;
        while ((jeton = test.prochainJeton()) != null) {
            System.out.println(jeton);
        }

        scanner.close();
	}
}
