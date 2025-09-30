package exo2;

import java.util.Scanner;

public class Hasheur {
	Graine graine;
	
	public int hash(String objet) {
		int hash = 0;
		Scanner scanner = new Scanner(System.in);
		for (int i=0;i<objet.length();i++) {
			hash = hash * graine.getRaison() + (int)objet.charAt(i);
		}
		return hash;
	}
	
	public void setGraine(Graine graine) {
		this.graine = graine;
	}
}
