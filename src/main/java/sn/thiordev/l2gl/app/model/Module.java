package sn.thiordev.l2gl.app.model;

//identité de Module = code uniquement
public class Module implements Affichable, Identifiable{

    private final String code;
    private final String libelle;

    public Module(String code, String libelle) {
        if(code == null || code.isEmpty()){
            throw new IllegalArgumentException("le code est null");
        }
        if(libelle == null || libelle.isEmpty()){
            throw new IllegalArgumentException("le libelle est null");
        }
        this.code = code;
        this.libelle = libelle;
    }

    public String getCode() {
        return code;
    }

    public String getLibelle() {
        return libelle;
    }

    @Override
    public String afficher() {
        return code + " " + libelle;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Module)) return false;
        Module module = (Module) o;
        return java.util.Objects.equals(code, module.code);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(code);
    }

    @Override
    public String toString() {
        return afficher();
    }

    @Override
    public String identifiant() {
        return code;
    }
}
