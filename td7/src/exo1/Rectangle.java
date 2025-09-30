package exo1;

import affichage.Couleur;

public class Rectangle extends Forme {
	private Point min;
	private Point max;
	
	public Point getMin() {
		return min;
	}

	public void setMin(Point min) {
		this.min = min;
	}

	public Point getMax() {
		return max;
	}

	public void setMax(Point max) {
		this.max = max;
	}
	
	public Rectangle(Point min, Point max, Couleur couleur) {
		super(couleur);
		this.max = max;
		this.min = min;
	}
	
	@Override
	public boolean contientPoint(Point point) {
		return (point.getX() >= min.getX() && point.getX() <= max.getX() && point.getY() >= min.getY() && point.getY() <= max.getY());
	}

}
