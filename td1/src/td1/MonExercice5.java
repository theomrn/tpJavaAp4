package td1;

import java.util.Scanner;

public class MonExercice5 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Entrez le cout total des marchandises : ");
		float amount = scanner.nextFloat();
		System.out.println("Voici la monaie à rendre : ");
		int bill = Math.floor(amount % 500);
		amount -= bill * 500;
		System.out.println(" - Billets de 500 e : "+ 500bill);
	}
}
