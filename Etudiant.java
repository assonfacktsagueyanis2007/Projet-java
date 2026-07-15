public class Etudiant extends Personne implements Evaluable {

    private String matricule;
    private double note;

    public Etudiant(String matricule, String nom, String prenom, double note) {
        super(nom, prenom);
        this.matricule = matricule;
        setNote(note);
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public double getNote() {
        return note;
    }

    public void setNote(double note) {
        if (note < 0 || note > 20) {
            System.out.println("Erreur : Note invalide");
        } else {
            this.note = note;
        }
    }

    @Override
    public String getRole() {
        return "Etudiant";
    }

    @Override
    public boolean estAdmis() {
        return note >= 10;
    }

    @Override
    public String getMention() {
        if (note >= 16) return "Excellent";
        if (note >= 14) return "Bien";
        if (note >= 10) return "Passable";
        return "Insuffisant";
    }

    @Override
    public String toString() {
        return matricule + " - " + nom + " " + prenom +
                " - Note: " + note + " - " + getMention();
    }
}
