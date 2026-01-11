package clinique;

public class Main {

    public static void main(String[] args) {

        CliniqueVeterinaire clinique = new CliniqueVeterinaire();

        Chien chien = new Chien("Rex", 5, 20.5, 70, "Labrador", true);
        Chat chat = new Chat("Misty", 3, 4.2, 80, "Gris", true);
        Oiseau oiseau = new Oiseau("Titi", 1, 0.3, 60, "Canari", true);

        clinique.ajouterAnimal(chien);
        clinique.ajouterAnimal(chat);
        clinique.ajouterAnimal(oiseau);

        clinique.afficherListeAnimaux();

        System.out.println("\n=== ACTIVITÉS DU JOUR ===\n");

        clinique.nourrir();
        clinique.afficherSanteAnimaux();

        System.out.println();
        clinique.recreationTemps();

        System.out.println();
        clinique.faireDormir();
        clinique.afficherSanteAnimaux();

        System.out.println("\n=== Activités spéciales ===\n");

        chien.jouer();
        chat.seGratter();
        oiseau.voler();

        clinique.afficherSanteAnimaux();
    }
}
