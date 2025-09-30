package td2;

import java.util.Scanner;

public class exo1 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int result = (int)(Math.random() * 99);
		int dizaine = result % 10;
		int entier = result - (dizaine * 10);
		
		dizaine = (dizaine * 5 + 4) * 2 + entier;
		
		System.out.println("Devinez le chiffre : ");
		result = scanner.nextInt();
		
		if (result == dizaine) {
			System.out.println("Wow ! Vous êtes vraiment un magicien ! ");
		}
		else {
			System.out.println("Il faut croire que la magie n’existe pas…");
		}
		
	}
}
