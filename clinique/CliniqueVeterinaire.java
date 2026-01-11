package clinique;

import java.util.ArrayList;
import java.util.List;

public class CliniqueVeterinaire {

    private List<Animal> animaux;

    public CliniqueVeterinaire() {
        animaux = new ArrayList<>();
    }

    public void ajouterAnimal(Animal a) {
        animaux.add(a);
    }

    public void afficherListeAnimaux() {
        for (Animal a : animaux) {
            System.out.println(a.getNom());
        }
    }

    public void nourrir() {
        for (Animal a : animaux) {
            a.manger();
        }
    }

    public void faireDormir() {
        System.out.println("=== Heure du sommeil ===");
        for (Animal a : animaux) {
            a.dormir();
        }
    }

    public void recreationTemps() {
        System.out.println("=== Récréation! ===");
        for (Animal a : animaux) {
            a.faireDuBruit();
        }
    }

    public void afficherSanteAnimaux() {
        for (Animal a : animaux) {
            AnimalDomestique ad = (AnimalDomestique) a;
            System.out.println(ad.getNom() + " - Santé : " + ad.getSante());
        }
    }

    public int compterAnimaux() {
        return animaux.size();
    }
}
