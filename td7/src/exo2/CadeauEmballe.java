public class CadeauEmballe extends Cadeau {
    private boolean deballe = false;

    public CadeauEmballe(Item item) {
        super(item);
    }

    @Override
    public String toString() {
        if (!deballe) {
            System.out.println("*déballe le cadeau*");
            deballe = true;
        }
        return item.toString();
    }
}
