public class App {
    public static void main(String[] args) {
        Humain theo = new Humain("Théo");

        // préférences
        theo.ajouterAime("Livre");
        theo.ajouterAime("JeuVideo");
        theo.ajouterDeteste("PaireDeChaussettes");

        // création des cadeaux
        Item zelda = new JeuVideo("Zelda : Breath of the Wild de Nintendo", 60, "Switch");
        Item chaussettes1 = new PaireDeChaussettes("chaussettes Bleu nuit", 15, "Bleu", "Le slip français");
        Item ellana = new Livre("Le pacte des marchombres : Ellana", 12, "Pierre Bottero");
        Item baldur = new JeuVideo("Baldur's Gate 3 de Larian Studios", 70, "PC");
        Item javaPourLesNuls = new Livre("Java pour les nuls", 20, "Barry Burd");
        Item chaussettes2 = new PaireDeChaussettes("chaussettes Gris", 20, "Gris", "Tommy Hilfiger");

        // simulation des cadeaux
        theo.recevoir(zelda);
        theo.recevoir(chaussettes1);
        theo.recevoir(new Cadeau(ellana));
        theo.recevoir(new Cadeau(baldur));
        theo.recevoir(new CadeauEmballe(javaPourLesNuls));
        theo.recevoir(new CadeauEmballe(chaussettes2));

        // total revente
        theo.afficherValeurRevente();
    }
}
