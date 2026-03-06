package sn.thiordev.l2gl.app.model;

public abstract class Personne {

    private String nom;

    private String email;

    protected Personne(String nom, String email) {
        if( nom == null ){
            throw new IllegalArgumentException("le nom est null");
        }
        if( email == null || !email.contains("@")){
            throw new IllegalArgumentException("l'email est null");
        }
        this.nom = nom;
        this.email = email;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public String identite(){
        return nom + " " + email;
    }

    @Override
    public String toString() {
        return identite();
    }

    public abstract String role();

    public final String carte() {
        return "ROLE: " + role() + "\n"
                + "IDENTITE: " + identite() + "\n"
                + "CONTACT: " + getEmail();
    }
}

