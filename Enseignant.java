public class Enseignant extends Personne {

    private String grade;

    public Enseignant(String nom, String prenom, String grade) {
        super(nom, prenom);
        this.grade = grade;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    @Override
    public String getRole() {
        return "Enseignant";
    }

    @Override
    public String toString() {
        return "Enseignant{" + nom + " " + prenom + ", grade=" + grade + '}';
    }
}
