package tn.esprit.gestionzoo.main;

import entities.Animal;
import entities.Zoo;

import java.util.Scanner;

public class ZooManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nom du zoo: ");
        String zooName = scanner.nextLine();
        System.out.print("Ville du zoo: ");
        String zooCity = scanner.nextLine();

        Zoo zoo = new Zoo(zooName, zooCity);

        int choix;
        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Ajouter un animal");
            System.out.println("2. Afficher les animaux");
            System.out.println("3. Supprimer un animal");
            System.out.println("4. Infos du zoo");
            System.out.println("0. Quitter");
            System.out.print("Choix: ");
            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {
                case 1:
                    System.out.print("Famille: ");
                    String family = scanner.nextLine();
                    System.out.print("Nom: ");
                    String name = scanner.nextLine();
                    System.out.print("Âge: ");
                    int age = scanner.nextInt();
                    System.out.print("Mammifère (true/false): ");
                    boolean isMammal = scanner.nextBoolean();
                    scanner.nextLine();
                    Animal a = new Animal(family, name, age, isMammal);
                    zoo.addAnimal(a);
                    break;
                case 2:
                    zoo.displayAnimals();
                    break;
                case 3:
                    System.out.print("Famille: ");
                    String rf = scanner.nextLine();
                    System.out.print("Nom: ");
                    String rn = scanner.nextLine();
                    System.out.print("Âge: ");
                    int ra = scanner.nextInt();
                    System.out.print("Mammifère (true/false): ");
                    boolean rm = scanner.nextBoolean();
                    scanner.nextLine();
                    Animal r = new Animal(rf, rn, ra, rm);
                    zoo.removeAnimal(r);
                    break;
                case 4:
                    zoo.displayZoo();
                    break;
                case 0:
                    System.out.println("Fin du programme");
                    break;
                default:
                    System.out.println("Choix invalide");
            }
        } while (choix != 0);

        scanner.close();
    }
}
