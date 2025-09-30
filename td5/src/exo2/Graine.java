package exo2;

import java.util.Scanner;

public class Graine {
	int raison;
	
	private boolean isPrimary(int number) {
		if (number < 2) {
			return false;
		}
		for (int i=2; i<=Math.sqrt(number);i++) {
			if (number % i == 0) {
				return false;
			}
		}
		return true;
	}
	
	public void setRaison(int raison) {
		if (isPrimary(raison)) {
			this.raison = raison;
		}
		else {
			int number = 0;
			Scanner scanner = new Scanner(System.in);
			while (!isPrimary(number)) {
				System.out.println("Veillez entrez un nombre premier");
				number = scanner.nextInt();
			}
			this.raison = raison;
		}
	}
	
	public int getRaison() {
		return this.raison;
	}
}
