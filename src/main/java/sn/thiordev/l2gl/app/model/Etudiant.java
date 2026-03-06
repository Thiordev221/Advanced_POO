package sn.thiordev.l2gl.app.model;

//identité de Etudiant = matricule uniquement
public final class Etudiant extends Personne implements Affichable, Identifiable{
    private final String matricule;

    public Etudiant(String nom, String email, String matricule) {
        super(nom, email);

        if (!matricule.matches("^\\d{4}-\\d{3}$")) {
            throw new IllegalAccessError("Matricule invalide");
        }
        this.matricule = matricule;
    }

    public String identite(){
        return super.identite() + " " + matricule;
    }

    @Override
    public String role() {
        return "etudiant";
    }

    public String getMatricule() {
        return matricule;
    }

    @Override
    public String afficher() {
        return matricule + " " + super.getNom();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Etudiant)) return false;
        Etudiant etudiant = (Etudiant) o;
        return java.util.Objects.equals(matricule, etudiant.matricule);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(matricule);
    }

    @Override
    public String identifiant() {
        return matricule;
    }
}
