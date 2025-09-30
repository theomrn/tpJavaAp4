package exo3;

import java.util.Scanner;

public class Assistant {
	private int spectatorAge;
	private int newValue;

	public void askSpectatorAge(Scanner sc) {
		System.out.println("Ecrivez votre âge sur le papier");
		this.spectatorAge = sc.nextInt();
		System.out.println("[Spectateur] écrit son age");
		System.out.println("[Spectateur] tend le papier à l'assistant");
		System.out.println("[Assistant] lit le papier");
		this.newValue = (((spectatorAge / 10)* 5)+4)*2 + (spectatorAge % 10);
		System.out.println("[Assistant] je vois le nombre " + newValue);
	}
	
	public int getSpectatorAge() {
		return spectatorAge;
	}

	public void setSpectatorAge(int spectatorAge) {
		this.spectatorAge = spectatorAge;
	}
	
	public int getNewValue() {
		return newValue;
	}
}
