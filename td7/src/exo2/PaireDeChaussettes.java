public class PaireDeChaussettes extends Item {
    private String couleur;
    private String marque;

    public PaireDeChaussettes(String description, double valeur, String couleur, String marque) {
        super(description, valeur);
        this.couleur = couleur;
        this.marque = marque;
    }

    @Override
    public String getType() {
        return "PaireDeChaussettes";
    }

    @Override
    public String toString() {
        return couleur + " de la marque " + marque;
    }
}
