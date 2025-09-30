package exo2;

public class De {
	private int nombreDeFace;
	
	public int jette() {
		int result = (int)Math.random() * nombreDeFace;
		System.out.println("resultat du lancer : " + result);
		return result;
	}
	
	public void setNombreDeFace(int nombreDeFace) {
		this.nombreDeFace = nombreDeFace;
	}
	
	public int getNombreDeFace() {
		return this.nombreDeFace;
	}
}
