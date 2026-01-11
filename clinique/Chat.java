package clinique;

public class Chat extends AnimalDomestique {

    private String couleur;
    private boolean estIndependant;

    public Chat(String nom, int age, double poids, int sante, String couleur, boolean estIndependant) {
        super(nom, age, poids, sante);
        this.couleur = couleur;
        this.estIndependant = estIndependant;
    }

    public String getCouleur() {
        return couleur;
    }

    public boolean isEstIndependant() {
        return estIndependant;
    }

    @Override
    public void faireDuBruit() {
        System.out.println(getNom() + " miaule : Miaou... miaou");
    }

    public void seGratter() {
        System.out.println(getNom() + " se gratte...");
        sante = Math.max(0, sante - 2);
    }
}
