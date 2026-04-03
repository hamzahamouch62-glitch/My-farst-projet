
import org.jetbrains.annotations.NotNull;

import java.util.Scanner;
import java.util.InputMismatchException;



public class Calculatrice {

    public void  Debut (@NotNull Scanner input) {

        try {
            System.out.print("Entrez le premier nombre : ");
            double n1 = input.nextDouble();

            System.out.print("Entrez l'opérateur  : ");
            char op = input.next().charAt(0);

            System.out.print("Entrez le deuxième nombre : ");
            double n2 = input.nextDouble();

            double resul = 0;
            boolean val = true;

            switch (op) {
                case '+':
                    resul = n1 + n2;
                    break;
                case '-':
                    resul = n1 - n2;
                    break;
                case '*':
                    resul = n1 * n2;
                    break;
                case '/':
                    if (n2 == 0) {
                        System.out.println("Erreur : La division par zéro est impossible !");
                        val = false;
                    } else {
                        resul = n1 / n2;
                    }
                    break;
                default:
                    System.out.println("Erreur : Opérateur invalide !");
                    val = false;
            }

            if (val) {
                System.out.println("Résultat : " + n1 + " " + op + " " + n2 + " = " + resul);
            }

        } catch (InputMismatchException g) {

            System.out.println("Erreur : Vous devez entrer des nombres valides !");
            input.nextLine();
        }
    }
}