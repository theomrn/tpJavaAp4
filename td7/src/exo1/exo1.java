package exo1;

import java.util.ArrayList;

import affichage.Couleur;
import exo1.Disque;


public class exo1 {
	public static void main(String[] args) {
		ArrayList<Forme> formes = new ArrayList<>();

        formes.add(new Disque(new Point(256, 256), 200, new Couleur(0, 0, 0)));
        formes.add(new Disque(new Point(256, 256), 190, new Couleur(1, 1, 0)));
        
		
		formes.add(new Disque(new Point(256, 300), 120, new Couleur(0, 0, 0))); 
        formes.add(new Disque(new Point(256, 280), 120, new Couleur(1, 1, 0)));
        formes.add(new Rectangle(new Point(100,250),new Point(400,350),new Couleur(1,1,0)));

        formes.add(new Disque(new Point(200, 200), 30, new Couleur(0, 0, 0)));
        formes.add(new Disque(new Point(310, 200), 30, new Couleur(0, 0, 0)));

        Oeuvre oeuvre = new Oeuvre(512, 512, formes);
        oeuvre.dessiner();

        new Thread(oeuvre).start(); 
	}
}
