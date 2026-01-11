package clinique;

public class Oiseau extends AnimalDomestique {

    private String espece;
    private boolean peutVoler;

    public Oiseau(String nom, int age, double poids, int sante, String espece, boolean peutVoler) {
        super(nom, age, poids, sante);
        this.espece = espece;
        this.peutVoler = peutVoler;
    }

    public String getEspece() {
        return espece;
    }

    public boolean isPeutVoler() {
        return peutVoler;
    }

    @Override
    public void faireDuBruit() {
        System.out.println(getNom() + " chante : Cui cui cui!");
    }

    public void voler() {
        if (peutVoler) {
            System.out.println(getNom() + " vole dans le ciel!");
        } else {
            System.out.println(getNom() + " ne peut pas voler...");
        }
    }
}
