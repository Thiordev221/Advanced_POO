package sn.thiordev.l2gl.app.model;

public class Registre<T extends Identifiable> {

    private final T[] elements;
    private int taille;

    @SuppressWarnings("unchecked")
    public Registre(int capacite) {

        if (capacite <= 0) {
            throw new IllegalArgumentException("Capacité invalide");
        }

        /*
        Java interdit la création directe de tableaux génériques.
        On crée donc un tableau d'Identifiable puis on fait un cast contrôlé vers T[].
        C'est sûr ici car on n'ajoutera que des objets de type T.
        */
        this.elements = (T[]) new Identifiable[capacite];
        this.taille = 0;
    }

    public void ajouter(T e) {

        if (e == null) {
            throw new IllegalArgumentException("Element null interdit");
        }

        if (taille == elements.length) {
            throw new IllegalStateException("Registre plein");
        }

        // vérifier doublon d'identité
        for (int i = 0; i < taille; i++) {
            if (elements[i].identifiant().equals(e.identifiant())) {
                throw new IllegalArgumentException("Doublon d'identité interdit");
            }
        }

        elements[taille] = e;
        taille++;
    }

    public T chercherParId(String id) {

        if (id == null) {
            return null;
        }

        for (int i = 0; i < taille; i++) {
            if (elements[i].identifiant().equals(id)) {
                return elements[i];
            }
        }

        return null;
    }

    public int taille() {
        return taille;
    }
}

