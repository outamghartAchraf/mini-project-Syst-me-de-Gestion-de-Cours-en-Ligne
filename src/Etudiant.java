import java.util.ArrayList;
import java.util.List;

public class Etudiant {
      int studentId;
      String nom;
      String email;
      List<Course> coursInscrits;

    public Etudiant(int studentId, String nom, String email) {
        this.studentId = studentId;
        this.nom = nom;
        this.email = email;
        this.coursInscrits = new ArrayList<>();
    }


    public void inscrire(Course c) {
        coursInscrits.add(c);
    }

    public void afficherCours() {
        System.out.println("Cours inscrits pour " + nom + " :");
        for (Course c : coursInscrits) {
            System.out.println("- " + c.titre);
        }
    }
}
