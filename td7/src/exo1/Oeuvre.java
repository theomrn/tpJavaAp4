package exo1;

import exo1.Forme;
import java.util.ArrayList;

import affichage.Couleur;
import affichage.Ecran;

public class Oeuvre extends Ecran{
	ArrayList<Forme> listeFigure = new ArrayList<>();

	public Oeuvre(int largeurEnPixels, int hauteurEnPixels, ArrayList<Forme> listeFigure) {
		super(largeurEnPixels, hauteurEnPixels);
		this.listeFigure = listeFigure;
	}

	public ArrayList<Forme> getListeFigure() {
		return listeFigure;
	}

	public void setListeFigure(ArrayList<Forme> listeFigure) {
		this.listeFigure = listeFigure;
	}
	
	public void superposer(Forme forme) {
		 this.listeFigure.add(forme);
	}
	
	public void dessiner() {
		for (int x = 0; x < getWidth(); x++) {
	        for (int y = 0; y < getHeight(); y++) {
	            Couleur couleurCourante = new Couleur(1.0, 1.0, 1.0);
	            for (Forme forme : listeFigure) {
	                if (forme.contientPoint(new Point(x,y))) {
	                    couleurCourante = forme.getCouleur(); 
	                    }
	            }
	            setPixel(x, y, couleurCourante);
	        }
	    }
	}

}
