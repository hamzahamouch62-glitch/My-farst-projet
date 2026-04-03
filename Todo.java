import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Scanner;


public class Todo {
    private ArrayList<String> listeTaches;

    public Todo() {
        this.listeTaches = new ArrayList<>();
    }

    public void Debut(Scanner input) {
        boolean retourToMenu = false;

        while (!retourToMenu) {
            System.out.println("\n Gestionnaire de Tâches ");
            System.out.println("1. Ajouter une tâche");
            System.out.println("2. Modifier une tâche");
            System.out.println("3. Supprimer une tâche");
            System.out.println("4. Afficher la liste");
            System.out.println("5. Retour au menu principal");
            System.out.print("Votre choix li baghi : ");

            String choix = input.next();
            input.nextLine();

            switch (choix) {
                case "1":
                    ajouterTache(input);
                    break;
                case "2":
                    modifierTache(input);
                    break;
                case "3":
                    supprimerTache(input);
                    break;
                case "4":
                    afficherTaches();
                    break;
                case "5":
                    retourToMenu = true;

                    break;
                default:
                    System.out.println("choix makaynx.");
            }
        }
    }

    private void ajouterTache(@NotNull Scanner input) { // @NotNull : imposible scanner tkon khawya
        System.out.print("Entrez la description de la nouvelle tâche : ");
        String tache = input.nextLine();
        listeTaches.add(tache);
        System.out.println("Tâche ajoutée avec succès !");
    }

    private void modifierTache(Scanner input) {
        afficherTaches();
        if (listeTaches.isEmpty()) return;

        System.out.print("Entrez nombre de la tâche à modifier : ");
        int index = lireNombreValide(input);

        if (index != -1) {
            System.out.print("Entrez la nouvelle description : ");
            String nouvelleTache = input.nextLine();
            listeTaches.set(index, nouvelleTache);
            System.out.println("Tâche modifiée avec succès !");
        }
    }

    private void supprimerTache(Scanner input) {
        afficherTaches();
        if (listeTaches.isEmpty()) return;         //liste khawya

        System.out.print("Entrez nombre de la tâche à supprimer : ");
        int index = lireNombreValide(input);

        if (index != -1) {
            listeTaches.remove(index);
            System.out.println("Tâche supprimée avec succès !");
        }
    }

    private void afficherTaches() {
        System.out.println("\n Liste actuelle des tâches ");
        if (listeTaches.isEmpty()) { // isEmpty : hiya list khawya
            System.out.println("La liste est vide.");
        } else {
            for (int i = 0; i < listeTaches.size(); i++) { // size() : hiya khasda b  Liste Dynamique (ArrayList)
                System.out.println("[" + i + "] " + listeTaches.get(i));
            }
        }

    }


    private int lireNombreValide(Scanner input) {
        try {
            int index = input.nextInt();
            input.nextLine();

            if (index >= 0 && index < listeTaches.size()) {
                return index;
            } else {
                System.out.println("Erreur : L'index n'existe pas dans la liste.");
                return -1;
            }
        } catch (Exception e) {
            System.out.println("Erreur : Veuillez entrer un nombre entier valide.");
            input.nextLine();
            return -1;
        }
    }
}