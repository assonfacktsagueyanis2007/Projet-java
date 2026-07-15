import java.util.Scanner;

public class Application {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Classe maClasse = new Classe("L2 GLSR");
        int choix;

        do {
            System.out.println("\n  MENU GESTION DE CLASSE   ");
            System.out.println("1. Ajouter un étudiant");
            System.out.println("2. Afficher tous les étudiants");
            System.out.println("3. Afficher les étudiants admis");
            System.out.println("4. Afficher le major de la classe");
            System.out.println("5. Trier les étudiants par note");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            choix = lireEntier(sc);

            switch (choix) {
                case 1:
                    ajouterEtudiant(sc, maClasse);
                    break;
                case 2:
                    maClasse.afficherListe();
                    break;
                case 3:
                    maClasse.afficherAdmis();
                    break;
                case 4:
                    Etudiant major = maClasse.getMajor();
                    System.out.println(major != null ? "Major de la classe : " + major
                                                       : "Aucun étudiant enregistré.");
                    break;
                case 5:
                    maClasse.trierParNote();
                    System.out.println("Tri effectué (ordre décroissant des notes).");
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide, réessayez.");
            }
        } while (choix != 0);

        sc.close();
    }

    private static void ajouterEtudiant(Scanner sc, Classe maClasse) {
        System.out.print("Matricule : ");
        String matricule = sc.nextLine();
        System.out.print("Nom : ");
        String nom = sc.nextLine();
        System.out.print("Prénom : ");
        String prenom = sc.nextLine();
        System.out.print("Note (0-20) : ");
        double note = lireDouble(sc);
        maClasse.ajouterEtudiant(new Etudiant(matricule, nom, prenom, note));
        System.out.println("Étudiant ajouté.");
    }

    private static int lireEntier(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Veuillez entrer un nombre entier valide : ");
            }
        }
    }

    private static double lireDouble(Scanner sc) {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Veuillez entrer un nombre valide : ");
            }
        }
    }
}
