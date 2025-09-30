package exo3;

import java.util.Scanner;

public class Magicien {
	Scanner sc;
	public int assitantValue;
	
	public void magicTour(Assistant assist) {
		System.out.println("[magicien] Je vais vous donner un papier blanc, ecrivez votre age dessus et donnez le à mon assistant");
		assist.askSpectatorAge(sc);
		this.assitantValue = assist.getNewValue() - 8;
		System.out.println("[magicien] Vous avez " + this.assitantValue + " ans !");
		System.out.println("L'audience applaudit");
	}
}
