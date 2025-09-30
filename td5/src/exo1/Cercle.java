package exo1;

public class Cercle {
	private Point centre;
	private double rayon;
	
	public boolean contientPoint(Point point) {
		double dx = point.getX() - centre.getX();
	    double dy = point.getY() - centre.getY();
	    double distance = Math.sqrt(dx * dx + dy * dy);
	    return distance <= rayon;
	}
	
	public double getRayon() {
		return rayon;
	}
	
	public void setRayon(double rayon) {
		// absolute value to avoid negative values
		this.rayon = Math.abs(rayon);
	}
	
	public Point getCentre() {
		return this.centre;
	}
	
	public void setCentre(double x, double y) {
		this.centre = new Point();
		centre.setX(x);
		centre.setY(y);
	}
}
