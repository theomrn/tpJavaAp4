package exo1;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Combien de points voulez vous fénérer ? (entre 1 et 100.000.000) ");
		int nbPoints = scanner.nextInt();
		int pointDansCercle = 0;
		Point point = new Point();
		Cercle cercle = new Cercle();
		cercle.setRayon(0.5);
		cercle.setCentre(0.5, 0.5);
		
		for (int i=0; i<nbPoints;i++) {
			point.setX(Math.random());
			point.setY(Math.random());
			if (cercle.contientPoint(point)) {
				pointDansCercle++;
			}
		}
		System.out.println(pointDansCercle);
		System.out.println(nbPoints);
		double piCalculer = (4.0 * (double)pointDansCercle) / (double)nbPoints;
		System.out.println("pi calculé = " + piCalculer);
	}
}
