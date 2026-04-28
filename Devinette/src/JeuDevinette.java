import java.util.Random;
import java.util.Scanner;

public class JeuDevinette {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int nombreSecret = random.nextInt(100) + 1;
        int tentativesMax = 10;
        boolean aGagne = false;

        System.out.println("--- Bienvenue au jeu de devinette ! ---");
        System.out.println("Devinez le nombre entre 1 et 100. Vous avez 10 essais.");

        for (int essai = 1; essai <= tentativesMax; essai++) {
            System.out.print("Essai n°" + essai + " : ");

            if (scanner.hasNextInt()) {
                int devinette = scanner.nextInt();

                if (devinette < nombreSecret) {
                    System.out.println("C'est plus !");
                } else if (devinette > nombreSecret) {
                    System.out.println("C'est moins !");
                } else {

                    System.out.println("Bravo ! Vous avez trouvé en " + essai + " essais.");
                    aGagne = true;
                    break;
                }
            } else {
                System.out.println("Veuillez entrer un nombre valide.");
                scanner.next();
                essai--;
            }
        }


        if (!aGagne) {
            System.out.println("\nDésolé vous avez Perdu ! Vos 10 essais sont épuisés.");
            System.out.println("Le nombre secret était : " + nombreSecret);
        }

        scanner.close();
    }
}