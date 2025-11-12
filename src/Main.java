import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static List<Etudiant> etudiants = new ArrayList<>();
    static List<Instructeur> instructeurs = new ArrayList<>();
    static List<Course> coursList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choix;
        do {
            System.out.println("=== Menu Gestion des Cours ===");
            System.out.println("1. Ajouter un étudiant");
            System.out.println("2. Ajouter un instructeur");
            System.out.println("3. Ajouter un cours");
            System.out.println("4. Inscrire un étudiant à un cours");
            System.out.println("5. Assigner un instructeur à un cours");
            System.out.println("6. Afficher les détails d’un cours");
            System.out.println("7. Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();

            switch (choix) {
                case 1 :
                    ajouterEtudiant();
                    break;
                case 2 :
                    ajouterInstructeur();
                    break;
                case 3:
                    ajouterCours();
                    break;
                case 4:
                 inscrireEnCoure();
                  break;
                case 5:
                    assignerInstructeurCourse();
                   break;
                case 6:
                    afficherDetailsCours();
                    break;
                case 7 :
                    System.out.println("Au revoir");
                    break;
                default :
                    System.out.println("Choix invalide !");
            }
        } while (choix != 7);
    }

    static void ajouterEtudiant() {
        System.out.print("ID Etudiant : ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Nom : ");
        String nom = sc.nextLine();
        System.out.print("Email : ");
        String email = sc.nextLine();
        etudiants.add(new Etudiant(id, nom, email));
        System.out.println("Étudiant ajout succesfly");
    }

    static void ajouterInstructeur() {
        System.out.print("ID Instructeur : ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Nom : ");
        String nom = sc.nextLine();
        System.out.print("Specialisation : ");
        String spec = sc.nextLine();
        instructeurs.add(new Instructeur(id, nom, spec));
        System.out.println("Instructeur ajoute succesfly");
    }

    static void ajouterCours() {
        System.out.print("ID Cours : ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Titre : ");
        String titre = sc.nextLine();
        System.out.print("Description : ");
        String desc = sc.nextLine();
        coursList.add(new Course(id, titre, desc));
        System.out.println("Cours ajoute succesfly");
    }

    static void inscrireEnCoure() {
        System.out.print("ID Etuiant : ");
        int idE = sc.nextInt();
        System.out.print("ID Cours : ");
        int idC = sc.nextInt();

        Etudiant e = null;
        Course c = null;

        for (Etudiant etudiant : etudiants){
            if(etudiant.studentId == idE) {
                e = etudiant ;
            }
        }

        for (Course course : coursList){
            if(course.courseId == idC){
                c = course;
            }
        }

        if(e != null && c != null) {
            c.ajouterEtudiant(e);
            e.inscrire(c);
            System.out.println("succesfly inscrire");

            e.afficherCours();
        }else{
            System.out.println("Etudiant or cource not found ");
        }

    }

    static void assignerInstructeurCourse() {
        System.out.print("ID Instructeur : ");
        int IDinst = sc.nextInt();

        System.out.print("ID Cours : ");
        int idC = sc.nextInt();
        sc.nextLine();

        Instructeur inst = null ;
        Course c = null;

        for (Instructeur instructeur : instructeurs){
            if(instructeur.instructorId == IDinst){
                inst = instructeur;
            }
        }

        for (Course course : coursList){
            if(course.courseId == idC){
                c = course;
            }
        }

        if(inst != null && c != null){
            c.assignerInstructeur(inst);
            inst.assignerCours(c);
            System.out.println("succesfly assigner");

            inst.afficherCours();
        }else{
            System.out.println("instructeur or course not found");
        }

    }

    static void afficherDetailsCours() {
        System.out.print("Entrez l’ID du cours : ");
        int idc = sc.nextInt();
        Course c = null ;

        for (Course course : coursList) {
            if(course.courseId == idc){
                c = course;
            }
        }

        if(c != null){
            c.afficherDetails();
        }else{
            System.out.println("this course not found");
        }

    }


    }




