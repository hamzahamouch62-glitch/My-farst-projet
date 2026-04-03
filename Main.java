import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        Calculatrice calculatrice = new Calculatrice();
        Todo todo = new Todo();
        Password passwordGen = new Password();

        boolean FinProgram = false;


        while (!FinProgram) {
            System.out.println("\n MENU PRINCIPAL");
            System.out.println("1 - Calculatrice Simple");
            System.out.println("2 - Gestionnaire de Tâches (To-Do List)");
            System.out.println("3 - Générateur de Mots de Passe");
            System.out.println("4 - SERTER");
            System.out.print("Veuillez choisir une application  : ");

            String choix = input.next(); // String bax maytblpokax lprogramme

            switch (choix) {
                case "1":
                    calculatrice.Debut(input);
                    break;
                case "2":
                    todo.Debut(input);
                    break;
                case "3":
                    passwordGen.Debut(input);
                    break;
                case "4":
                    System.out.println("Merci d'avoir utilisé notre application. Au revoir !");
                    FinProgram = true;
                    break;
                default:
                    System.out.println("Erreur : Choix invalide. Veuillez réessayer.");
            }
        }

        input.close();
    }


}