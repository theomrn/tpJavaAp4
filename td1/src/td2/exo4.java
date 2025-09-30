package td2;

import java.util.Scanner;

public class exo4 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("A ?");
		int a = scanner.nextInt();
		System.out.println("B ?");
		int b = scanner.nextInt();
		
		PGCD(a,b);
	}
	
	public static void PGCD(int a, int b) {
		
		int R = Math.max(a, b) / Math.min(a, b);
		
		if (R == 0) {
			System.out.println(Math.min(a, b));
			return;
		}
		else {
			PGCD(R,Math.min(a, b));
			return;
		}
		
	}
}
