package ecole;

public class main {

    public static void main(String[] args) {

        // Création de deux étudiants
        Etudiant e1 = new Etudiant(
            "firas", "rzeigui",
            "firas@gmail.com", "E001"
        );

        Etudiant e2 = new Etudiant(
            "minyar", "stili",
            "minyar@gmail.com", "E002"
        );

        // Ajout des notes
        e1.ajouterNote(17);
        e1.ajouterNote(11);
        e1.ajouterNote(10);

        e2.ajouterNote(17);
        e2.ajouterNote(10);
        e2.ajouterNote(11);

        // Création de deux enseignants
        Enseignant ens1 = new Enseignant(
            "ala", "ameur",
            "ala@gmail.com",
            "Informatique", 20
        );

        Enseignant ens2 = new Enseignant(
            "oula", "Hamida",
            "oula@gmail.com",
            "Gestion", 18
        );

        // Tableau polymorphique
        Personne[] personnes = {
            e1, e2, ens1, ens2
        };

        // Parcours du tableau
        for (int i = 0; i < personnes.length; i++) {

            System.out.println("----------------------");

            personnes[i].afficherInfos();
        }
    }
}
