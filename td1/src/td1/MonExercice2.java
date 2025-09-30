package td1;

import java.util.Scanner;

public class MonExercice2 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Pensez secrètement à votre âge.\n"
				+ "• Multipliez son chiﬀre des dizaines par 5.\n"
				+ "• Ajoutez 4.\n"
				+ "• Multipliez par 2.\n"
				+ "• Ajoutez enfin le chiﬀre des unités de votre âge.");
		
		System.out.println("Donner le résultat : ");
		int result = scanner.nextInt();
		result -= 8;
		System.out.println("Vous avez : " + result + " ans");
	}
}
