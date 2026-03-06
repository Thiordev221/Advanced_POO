package sn.thiordev.l2gl.app;

import sn.thiordev.l2gl.app.model.*;
import sn.thiordev.l2gl.app.model.Module;

public class Main {
    static void main() {
//        Personne etudiant = new Etudiant("abdou", "thior@", "thio456");
//        System.out.println( etudiant.identite());
//
//        //Implémentation d'interface
//        Affichable[] elements = {
//                new Module("MATH01", "Mathématiques"),
//                new Module("ANG01", "Mathématiques"),
//                new Module("PYTH01", "Mathématiques"),
//                new Module("JAVA01", "Mathématiques"),
//        };
//
//        for( Affichable element : elements){
//            System.out.println(element.afficher());
//        }

        Etudiant e1 = new Etudiant("Abdoulaye", "abdou@gmail.com", "2024-001");
        Module m1 = new Module("Programmation", "Java");

        Note n1 = new Note(e1, m1, 8);
        Note n2 = new Note(e1, m1, 12);
        Note n3 = new Note(e1, m1, 17);

        System.out.println("Note 1 : " + n1.getValeur());
        System.out.println("Validée : " + n1.estValidee());
        System.out.println("Mention : " + n1.mention());

        System.out.println("------------------");

        System.out.println("Note 2 : " + n2.getValeur());
        System.out.println("Validée : " + n2.estValidee());
        System.out.println("Mention : " + n2.mention());

        System.out.println("------------------");

        System.out.println("Note 3 : " + n3.getValeur());
        System.out.println("Validée : " + n3.estValidee());
        System.out.println("Mention : " + n3.mention());

        // Correction d'une note
        n1.setValeur(11);
        System.out.println("------------------");
        System.out.println("Nouvelle note 1 : " + n1.getValeur());
        System.out.println("Mention : " + n1.mention());


        //TEST PARTIE equals & hashCode
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println("Partie equals & hashCode :");
        Etudiant el = new Etudiant("Ali", "ali@mail.com", "2024-001");
        Etudiant el2 = new Etudiant("Ali", "ali@mail.com", "2024-001");

        System.out.println("Etudiants equals : " + el.equals(el2));
        System.out.println("Etudiants == : " + (el == el2));

        Module mod1 = new Module("JAVA01", "Programmation Java");
        Module mod2 = new Module("JAVA01", "Programmation Java");

        System.out.println("Modules equals : " + mod1.equals(mod2));
        System.out.println("Modules == : " + (mod1 == mod2));

        Note no1 = new Note(e1, mod1, 12);
        Note no2 = new Note(el, mod2, 18);

        System.out.println("Notes equals (identité identique mais valeur différente) : " + no1.equals(no2));

        System.out.println(el.carte());


        //Test Duo
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println("Partie duo :");
        Duo<String, Etudiant> duo = new Duo<>("etudiant1", el);
        System.out.println(duo);
        Duo<Module, Note> duo2 = new Duo<>(mod1, no1);
        Duo<Etudiant, String> duo3 = new Duo<>(el, "etudiant1");
        System.out.println(duo2);
//        System.out.println("verification de l'importance de l'ordre des types: " + duo3.equals(duo));



        //Test de TableauxUtils

        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println("Test de TableauxUtils :");
        Etudiant etudiant1 = new Etudiant("Ali", "ali@mail.com", "2024-001");
        Etudiant etudiant2 = new Etudiant("Moussa", "moussa@mail.com", "2024-002");

        Etudiant[] etudiants = {etudiant1, etudiant2};

        System.out.println("Index Etudiant : " +
                TableauxUtils.indexOf(etudiants, etudiant2));

        // Test avec Module
        Module module1 = new Module("JAVA01", "Java");
        Module module2 = new Module("WEB01", "Web");
        Module[] modules = {module1, module2};

        System.out.println("Index Module : " +
                TableauxUtils.indexOf(modules, module2));

        // Test avec String
        String[] mots = {"Java", "Python", "C++"};

        System.out.println("Index String : " +
                TableauxUtils.indexOf(mots, "Python"));

        // Test absence
        System.out.println("Index absent : " +
                TableauxUtils.indexOf(mots, "Rust"));



        //Tests pour les registres
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println("Tests pour les registres :");
        Registre<Etudiant> registreEtudiants = new Registre<>(10);
        Registre<Module> registreModules = new Registre<>(10);

        Etudiant et1 = new Etudiant("Ali", "ali@mail.com", "2024-001");
        Etudiant e2 = new Etudiant("Moussa", "moussa@mail.com", "2024-002");
        Etudiant e3 = new Etudiant("Ali2", "ali2@mail.com", "2024-001"); // même matricule

        registreEtudiants.ajouter(et1);
        registreEtudiants.ajouter(e2);

        System.out.println("Taille registre étudiants : " + registreEtudiants.taille());

        // test recherche
        Etudiant trouve = registreEtudiants.chercherParId("2024-001");
        System.out.println("Etudiant trouvé : " + trouve.afficher());

        // test doublon
        try {
            registreEtudiants.ajouter(e3);
        } catch (Exception ex) {
            System.out.println("Exception doublon : " + ex.getMessage());
        }

        // Modules
        Module mo1 = new Module("JAVA01", "Java");
        Module m2 = new Module("WEB01", "Web");

        registreModules.ajouter(mo1);
        registreModules.ajouter(m2);

        Module moduleTrouve = registreModules.chercherParId("JAVA01");
        System.out.println("Module trouvé : " + moduleTrouve.afficher());
    }
}
