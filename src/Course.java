import java.util.ArrayList;
import java.util.List;

public class Course {
      int courseId;
      String titre;
      String description;
      Instructeur instructeur;
      List<Etudiant> etudiants;

    public Course(int courseId, String titre, String description) {
        this.courseId = courseId;
        this.titre = titre;
        this.description = description;
        this.etudiants = new ArrayList<>();
    }


    public void ajouterEtudiant(Etudiant e) {
        etudiants.add(e);
        e.inscrire(this);
    }

    public void assignerInstructeur(Instructeur i) {
        this.instructeur = i;
        i.assignerCours(this);
    }

    public void afficherDetails() {
        System.out.println("=== Details du cours ===");
        System.out.println("Titre: " + titre);
        System.out.println("Description: " + description);
        if (instructeur != null)
            System.out.println("Instructeur: " + instructeur.nom);
        else
            System.out.println("Aucun instructeur assigné.");
        System.out.println("Etudiants inscrit:");
        for (Etudiant e : etudiants) {
            System.out.println("- " + e.nom);
        }
    }
}
