import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;


public class Password {
    private ArrayList<String> BD;

    private static final String CARACTERES= "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    public Password() {

        this.BD = new ArrayList<>();
    }

    public void Debut(Scanner input) {
        System.out.println("\n Générateur de Mots de Passe Unique ");

        int code = 0;
        boolean tailleValide = false;

        while (!tailleValide) {
            try {
                System.out.print("Entrez la taille désirée pour le mot de passe (ex: 8, 30) : ");
                code = input.nextInt();

                if (code > 0) {
                    tailleValide = true;
                } else {
                    System.out.println("Erreur : La taille doit être un nombre positif.");
                }
            } catch (Exception e) {
                System.out.println("Erreur : Veuillez entrer un nombre entier.");
                input.nextLine();
            }
        }

        String newMotDePasse;

        do {
            newMotDePasse = genererMotDePasse(code);
        } while (BD.contains(newMotDePasse));

        BD.add(newMotDePasse);

        System.out.println("Mot de passe généré avec succès : " + newMotDePasse);
        System.out.println("Total de mots de passe générés dans cette session : " + BD.size());
    }

// @NotNull : imposible return == Null
    private @NotNull String genererMotDePasse(int taille) {
        Random random = new Random();
        StringBuilder ham = new StringBuilder(taille);

        for (int i = 0; i < taille; i++) {
            int indexAleatoire = random.nextInt(CARACTERES.length());
            ham.append(CARACTERES.charAt(indexAleatoire));
        }

        return ham.toString();
    }
}