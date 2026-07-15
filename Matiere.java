public class Matiere {

    private String code;
    private String libelle;
    private int coefficient;

    public Matiere() {
    }

    public Matiere(String code, String libelle, int coefficient) {
        this.code = code;
        this.libelle = libelle;
        this.coefficient = coefficient;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public int getCoefficient() {
        return coefficient;
    }

    public void setCoefficient(int coefficient) {
        this.coefficient = coefficient;
    }

    @Override
    public String toString() {
        return "Matiere{" +
                "code='" + code + '\'' +
                ", libelle='" + libelle + '\'' +
                ", coefficient=" + coefficient +
                '}';
    }
}
