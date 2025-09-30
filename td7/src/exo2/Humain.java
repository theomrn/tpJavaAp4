import java.util.ArrayList;
import java.util.List;

public class Humain {
    private String nom;
    private List<String> aime;
    private List<String> deteste;
    private double valeurRevente = 0;

    public Humain(String nom) {
        this.nom = nom;
        this.aime = new ArrayList<>();
        this.deteste = new ArrayList<>();
    }

    public void ajouterAime(String type) {
        aime.add(type);
    }

    public void ajouterDeteste(String type) {
        deteste.add(type);
    }

    public void recevoir(Item item) {
        if (aime.contains(item.getType())) {
            System.out.println("J'avais justement besoin de " + item);
        } else if (deteste.contains(item.getType())) {
            System.out.println("Désolé mais je ne suis pas fan des " + item.getType().toLowerCase() + "s");
            valeurRevente += item.getValeur() / 2;
        } else {
            System.out.println("Merci de m'avoir donné " + item);
        }
    }

    public void afficherValeurRevente() {
        System.out.printf("En revendant 50%% moins cher, il y en a pour %.2f euros au total.%n", valeurRevente);
    }
}
