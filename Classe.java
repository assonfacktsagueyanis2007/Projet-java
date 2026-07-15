public class Classe {

    private String nomClasse;
    private Etudiant[] listeEtudiants;
    private int nbEtudiants;

    public Classe(String nomClasse) {
        this.nomClasse = nomClasse;
        this.listeEtudiants = new Etudiant[50];
        this.nbEtudiants = 0;
    }

    public void ajouterEtudiant(Etudiant e) {
        if (nbEtudiants < listeEtudiants.length) {
            listeEtudiants[nbEtudiants] = e;
            nbEtudiants++;
        } else {
            System.out.println("Erreur : la classe est pleine (50 étudiants max).");
        }
    }

    public void afficherListe() {
        System.out.println("=== Liste des étudiants de " + nomClasse + " ===");
        for (int i = 0; i < nbEtudiants; i++) {
            System.out.println(listeEtudiants[i]);
        }
    }

    public Etudiant rechercherEtudiant(String matricule) {
        for (int i = 0; i < nbEtudiants; i++) {
            if (listeEtudiants[i].getMatricule().equals(matricule)) {
                return listeEtudiants[i];
            }
        }
        return null;
    }

    public double calculerMoyenneGenerale() {
        if (nbEtudiants == 0) return 0;
        double somme = 0;
        for (int i = 0; i < nbEtudiants; i++) {
            somme += listeEtudiants[i].getNote();
        }
        return somme / nbEtudiants;
    }

    public void afficherAdmis() {
        System.out.println("=== Étudiants admis ===");
        for (int i = 0; i < nbEtudiants; i++) {
            if (listeEtudiants[i].estAdmis()) {
                System.out.println(listeEtudiants[i]);
            }
        }
    }

    public void trierParNote() {
        for (int i = 0; i < nbEtudiants - 1; i++) {
            for (int j = 0; j < nbEtudiants - 1 - i; j++) {
                if (listeEtudiants[j].getNote() < listeEtudiants[j + 1].getNote()) {
                    Etudiant temp = listeEtudiants[j];
                    listeEtudiants[j] = listeEtudiants[j + 1];
                    listeEtudiants[j + 1] = temp;
                }
            }
        }
    }

    public Etudiant getMajor() {
        if (nbEtudiants == 0) return null;
        Etudiant major = listeEtudiants[0];
        for (int i = 1; i < nbEtudiants; i++) {
            if (listeEtudiants[i].getNote() > major.getNote()) {
                major = listeEtudiants[i];
            }
        }
        return major;
    }

    public String getNomClasse() {
        return nomClasse;
    }

    public int getNbEtudiants() {
        return nbEtudiants;
    }
}
