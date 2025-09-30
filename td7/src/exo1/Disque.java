package exo1;

import affichage.Couleur;

public class Disque extends Forme{
	private Point centre;
	private float rayon;
	
	public Disque(Point centre, float rayon, Couleur couleur) {
		super(couleur);
		this.centre = centre;
		this.rayon = rayon;
	}	
	
	@Override 
	public boolean contientPoint(Point point) {
		double dx = point.getX() - centre.getX();
	    double dy = point.getY() - centre.getY();
	    double distance = Math.sqrt(dx * dx + dy * dy);
	    return distance <= rayon;
	}
	
	public Point getCentre() {
		return centre;
	}



	public void setCentre(Point centre) {
		this.centre = centre;
	}



	public float getRayon() {
		return rayon;
	}



	public void setRayon(float rayon) {
		this.rayon = rayon;
	}
}
