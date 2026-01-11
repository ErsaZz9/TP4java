package clinique;

public abstract class AnimalDomestique implements Animal {

    protected String nom;
    protected int age;
    protected double poids;
    protected int sante;

    public AnimalDomestique(String nom, int age, double poids, int sante) {
        this.nom = nom;
        this.age = age;
        this.poids = poids;
        this.sante = sante;
    }

    public String getNom() {
        return nom;
    }

    public int getAge() {
        return age;
    }

    public double getPoids() {
        return poids;
    }

    public int getSante() {
        return sante;
    }

    @Override
    public void manger() {
        sante = Math.min(100, sante + 10);
    }

    @Override
    public void dormir() {
        sante = Math.min(100, sante + 15);
    }

    @Override
    public abstract void faireDuBruit();
}
