public class Livre extends Item {
    private String auteur;

    public Livre(String description, double valeur, String auteur) {
        super(description, valeur);
        this.auteur = auteur;
    }

    @Override
    public String getType() {
        return "Livre";
    }

    @Override
    public String toString() {
        return description + " (écrit par " + auteur + ")";
    }
}
