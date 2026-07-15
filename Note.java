public class Note {

    private Matiere matiere;
    private double valeur;

    public Note(Matiere matiere, double valeur) {
        this.matiere = matiere;
        this.valeur = valeur;
    }

    public double getNotePonderee() {
        return valeur * matiere.getCoefficient();
    }

    public Matiere getMatiere() {
        return matiere;
    }

    public double getValeur() {
        return valeur;
    }

    @Override
    public String toString() {
        return "Note{" + matiere.getLibelle() +
                ", valeur=" + valeur +
                ", pondérée=" + getNotePonderee() + '}';
    }
}
