/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tppressing;

/**
 * Gestion d’un pressing
 *
 * NOMS: THOMAS, AMBROSINI PRENOMS:Aelya, Tristan TP5 à TP7, grp H 04/12/26
 *
 * @author trimb
 */
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class TPPressing {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {

        double[][] tabTarifs = {
            {8.0, 12.0, 14.0},
            {4.0, 4.20, 4.40},
            {3.0, 4.50, 5.25},
            {5.0, 5.0, 8.0}

        };

        Etablissement c7 = new Etablissement("Press", tabTarifs);

        c7.depuisFichierClients();
        c7.depuisFichierDepots();
        c7.afficher();

        Scanner sc = new Scanner(System.in);
        String choix;
        do {
            System.out.println();
            System.out.println("1. Déposer des vêtements");
            System.out.println("2. Récupérer des vêtements");
            System.out.println("3. Lister les dépôts d'une date");
            System.out.println("4. Lister les dépôts d'un client entre deux dates");
            System.out.println("5. Afficher l'établissement");
            System.out.println("0. Quitter");
            System.out.print("Votre choix: ");
            choix = sc.nextLine();

            switch (choix) {
                case "1":
                    c7.deposer();
                    break;
                case "2":
                    c7.retirer();
                    break;
                case "3":
                    System.out.print("Date: ");
                    LocalDate date = LocalDate.parse(sc.nextLine());
                    c7.lister(date);
                    break;
                case "4":
                    System.out.print("Nom du client: ");
                    String nom = sc.nextLine();
                    System.out.print("Numéro de téléphone: ");
                    String tel = sc.nextLine();
                    System.out.print("Date de début: ");
                    LocalDate debut = LocalDate.parse(sc.nextLine());
                    System.out.print("Date de fin: ");
                    LocalDate fin = LocalDate.parse(sc.nextLine());
                    c7.lister(nom, tel, debut, fin);
                    break;
                case "5":
                    c7.afficher();
                    break;
                case "0":
                    break;
                default:
                    System.out.println("Choix invalide.");
                    break;
            }
        } while (!choix.equals("0"));

        c7.versFichierClients();
        c7.versFichierDepots();
        System.out.println("Données sauvegardées. Au revoir ");
    }

    private static void testsPartie1() {
        Client c1 = new Client("Tristan", "000");
        System.out.println(c1);

        PrestationExpress c3 = new PrestationExpress('B', true);
        System.out.println(c3);

        PrestationStandard c4 = new PrestationStandard('B');
        System.out.println(c4);

        PrestationIntensive c5 = new PrestationIntensive('A', 3);
        System.out.println(c5);

        Depot c6 = new Depot(2, c1, c4, 1.1, LocalDateTime.now());
        System.out.println(c6);
    }

}
