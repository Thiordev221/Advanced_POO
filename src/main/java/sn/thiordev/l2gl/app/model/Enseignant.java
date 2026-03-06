package sn.thiordev.l2gl.app.model;

class Enseignant extends Personne{

    private final String numeroSomme;

    public Enseignant(String nom, String email, String numeroSomme) {
        super(nom, email);
        this.numeroSomme = numeroSomme;
    }

    @Override
    public String role() {
        return "ensiegnant";
    }
}
