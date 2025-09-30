package exo1;

import affichage.Couleur;

public class Forme {
	private Couleur couleur;

	public Forme(Couleur couleur) {
		this.couleur = couleur;
	}
	
	public void setCouleur(Couleur couleur) {
		this.couleur = couleur;
	}
	
	public Couleur getCouleur() {
		return this.couleur;
	}
	
	public boolean contientPoint(Point point) {
		System.out.println("impossible de savoir si le point est dedans sans définir la forme");
		return false;
	}
}
