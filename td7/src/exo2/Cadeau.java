public class Cadeau extends Item {
    protected Item item;

    public Cadeau(Item item) {
        super(item.getDescription(), item.getValeur());
        this.item = item;
    }

    @Override
    public String getType() {
        return item.getType();
    }

    @Override
    public String toString() {
        return item.toString();
    }
}
