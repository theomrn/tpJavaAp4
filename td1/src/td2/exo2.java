package td2;

import java.util.Scanner;

public class exo2 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

        System.out.print("Entrez le coût total des marchandises : ");
        double cout = scanner.nextDouble();

        System.out.print("Entrez l'argent que donne le client : ");
        double donne = scanner.nextDouble();

        double rendu = donne - cout;
        
        if (rendu >= 500) {
        	int billet500 = (int)rendu / 500;
        	rendu -= billet500*500;
        	System.out.println("billet de 500 rendu : " + billet500);
        }
        
        if (rendu >= 200) {
        	int billet200 = (int)rendu / 200;
        	rendu -= billet200*200;
        	System.out.println("billet de 200 rendu : " + billet200);
        }
        
        if (rendu >= 100) {
        	int billet100 = (int)rendu / 100;
        	rendu -= billet100*100;
        	System.out.println("billet de 100 rendu : " + billet100);
        }
        
        if (rendu >= 500) {
        	int billet50 = (int)rendu / 50;
        	rendu -= billet50*50;
        	System.out.println("billet de 50 rendu : " + billet50);
        }
        
        if (rendu >= 20) {
        	int billet20 = (int)rendu / 20;
        	rendu -= billet20*20;
        	System.out.println("billet de 20 rendu : " + billet20);
        }
	}
}
