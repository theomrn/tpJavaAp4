public class Item {
    protected String description;
    protected double valeur;

    public Item(String description, double valeur) {
        this.description = description;
        this.valeur = valeur;
    }

    public String getDescription() {
        return description;
    }

    public double getValeur() {
        return valeur;
    }

    public String getType() {
        return "Item";
    }

    @Override
    public String toString() {
        return description;
    }
}
