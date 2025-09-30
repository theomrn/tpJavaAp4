public class JeuVideo extends Item {
    private String plateforme;

    public JeuVideo(String description, double valeur, String plateforme) {
        super(description, valeur);
        this.plateforme = plateforme;
    }

    @Override
    public String getType() {
        return "JeuVideo";
    }

    @Override
    public String toString() {
        return description + ", sur " + plateforme;
    }
}
