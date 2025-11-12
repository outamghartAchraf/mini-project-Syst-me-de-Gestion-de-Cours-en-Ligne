import java.util.ArrayList;
import java.util.List;

public class Instructeur {
    int instructorId;
    String nom;
    String specialisation;
    List<Course> coursAssignes;

    public Instructeur(int instructorId, String nom, String specialisation) {
        this.instructorId = instructorId;
        this.nom = nom;
        this.specialisation = specialisation;
        this.coursAssignes = new ArrayList<>();
    }


    public void assignerCours(Course c) {
        coursAssignes.add(c);
    }

    public void afficherCours() {
        System.out.println("Cours assignés à " + nom + " :");
        for (Course c : coursAssignes) {
            System.out.println("- " + c.titre);
        }
    }
}
