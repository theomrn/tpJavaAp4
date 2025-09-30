package affichage;

import java.awt.image.BufferedImage;
import java.awt.Color;
import javax.swing.JPanel;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.ImageIcon;

public class Fenetre extends JPanel {

    private static final long serialVersionUID = 1L;
    
    private int largeurEnPixels;
    private int hauteurEnPixels;
    
    private BufferedImage source;
    
    private JFrame cadre;
    
    public int getLargeurEnPixels () {
    	
    	return this.largeurEnPixels;
    	
    }
    
    public int getHauteurEnPixels () {
    	
    	return this.hauteurEnPixels;
    	
    }
    
    public void ouvrir (int largeurEnPixels, int hauteurEnPixels) {
    	
    	if (this.largeurEnPixels > 0 || this.hauteurEnPixels > 0)
    		throw new IllegalStateException ("Cette fenêtre est déjà ouverte");
    		
		if (largeurEnPixels <= 0)
			throw new IllegalArgumentException ("Impossible de créer un écran de largeur " + largeurEnPixels);
		
		if (hauteurEnPixels <= 0)
			throw new IllegalArgumentException ("Impossible de créer un écran de hauteur " + hauteurEnPixels);
    	
    	this.largeurEnPixels = largeurEnPixels;
    	this.hauteurEnPixels = hauteurEnPixels;

        this.source = new BufferedImage (largeurEnPixels, hauteurEnPixels, BufferedImage.TYPE_4BYTE_ABGR);
        
        ImageIcon icone = new ImageIcon (this.source);
        JLabel label = new JLabel (icone);
        this.add (label);
    	
        for (int x = 0; x < largeurEnPixels; x++) {

        	for (int y = 0; y < hauteurEnPixels; y++) {
            	
                Color noir = new Color (0, 0, 0, 0);
                this.source.setRGB (x, y, noir.getRGB ());
                
            }
        	
        }
        
        this.cadre = new JFrame ("Écran de " + this.largeurEnPixels + " par " + this.hauteurEnPixels);
		this.cadre.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
        this.cadre.add (this);
        this.cadre.setLocationByPlatform (true);
        this.cadre.pack ();
        this.cadre.setVisible (true);
        
    }
    
    private void setCouleurPixel (int x, int y, Color couleur) {
		
		if (x < 0 || x >= this.largeurEnPixels || y < 0 || y >= this.hauteurEnPixels)
			throw new ArrayIndexOutOfBoundsException ("Le pixel (" + x + ", " + y + ") est hors du champ pour un écran de " + this.getWidth () + " par " + this.getHeight () + ".");
		
		this.source.setRGB (x, y, couleur.getRGB ());
    	
    }
	
	public void noircirPixel (int x, int y) {
		
		this.setCouleurPixel (x, y, new Color (0, 0, 0));
		
	}
	
	public void blanchirPixel (int x, int y) {
		
		this.setCouleurPixel (x, y, new Color (255, 255, 255));
		
	}
	
	public void rafraichir () {
		
		this.repaint ();
		
	}
	
	@Override
	public int getWidth() {
		
		return this.largeurEnPixels;
		
	}
	
	@Override
	public int getHeight() {
		
		return this.hauteurEnPixels;
		
	}
    
}