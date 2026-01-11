package clinique;

public class Chien extends AnimalDomestique {

    private String race;
    private boolean estAffectueux;

    public Chien(String nom, int age, double poids, int sante, String race, boolean estAffectueux) {
        super(nom, age, poids, sante);
        this.race = race;
        this.estAffectueux = estAffectueux;
    }

    public String getRace() {
        return race;
    }

    public boolean isEstAffectueux() {
        return estAffectueux;
    }

    @Override
    public void faireDuBruit() {
        System.out.println(getNom() + " aboie : Woof! Woof!");
    }

    public void jouer() {
        System.out.println(getNom() + " joue avec enthousiasme!");
        sante = Math.min(100, sante + 5);
    }
}
