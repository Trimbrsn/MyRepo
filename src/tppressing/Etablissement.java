package tppressing;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

/**
 *
 * @author trimb
 */
public class Etablissement {

    private static final int MAX_CLIENTS = 100;
    private static final int MAX_DEPOTS = 100;
    private static final String FICH_CLIENTS = "FichierClients.txt";
    private static final String FICH_DEPOTS = "FichierDepots.txt";

    private String nom;
    private int nbreClients;
    private int nbreDepots;
    private Client[] tabClients;
    private Depot[] tabDepots;
    private double[][] tabTarifs;

    public Etablissement(String nom, double[][] tabTarifs) {
        this.nom = nom;
        this.tabTarifs = tabTarifs;
        this.nbreClients = 0;
        this.nbreDepots = 0;
        this.tabClients = new Client[MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];
    }

    public void afficher() {
        System.out.println("Établissement: " + nom);
        System.out.println("Nombre de clients: " + nbreClients);
        System.out.println("Nombre de dépôts: " + nbreDepots);
    }

    public Client rechercher(String nom, String tel) {
        for (int i = 0; i < nbreClients; i++) {
            if (tabClients[i].getNom().equals(nom) && tabClients[i].getTel().equals(tel)) {
                return tabClients[i];
            }
        }
        return null;
    }

    public Client ajouter(String nom, String tel) {
        return ajouter(nom, tel, null);

    }

    public Client ajouter(String nom, String tel, String email) {
        if (nbreClients >= MAX_CLIENTS) {
            System.out.println("Le tableau est plein");
            return null;
        }

        Client nouveauClient = new Client(nom, tel, email);

        int i = nbreClients;
        while (i > 0 && tabClients[i - 1].placerApres(nouveauClient)) {
            tabClients[i] = tabClients[i - 1];
            i--;
        }
        tabClients[i] = nouveauClient;

        nbreClients++;
        return nouveauClient;

    }

    public double ajouter(Client client, char categorie) {
        if (nbreDepots >= MAX_DEPOTS) {
            System.out.println("Erreur, tableau plein");
            return 0.0;
        }

        Prestation prest = new PrestationStandard(categorie);

        double prix = prest.nettoyage(tabTarifs);
        prix = Math.round(prix * 100) / 100.0;

        int numDepot = nbreDepots + 1;
        Depot nouveauDepot = new Depot(numDepot, client, prest, prix, java.time.LocalDateTime.now());

        tabDepots[nbreDepots] = nouveauDepot;
        nbreDepots++;

        return prix;
    }

    public double ajouter(Client client, char categorie, boolean repassage) {
        if (nbreDepots >= MAX_DEPOTS) {
            System.out.println("Erreur, tableau plein");
            return 0.0;
        }

        Prestation prest = new PrestationExpress(categorie, repassage);

        double prix = prest.nettoyage(tabTarifs);
        prix = Math.round(prix * 100) / 100.0;

        int numDepot = nbreDepots + 1;
        Depot nouveauDepot = new Depot(numDepot, client, prest, prix, java.time.LocalDateTime.now());

        tabDepots[nbreDepots] = nouveauDepot;
        nbreDepots++;

        return prix;
    }

    public double ajouter(Client client, char categorie, int typeTache) {
        if (nbreDepots >= MAX_DEPOTS) {
            System.out.println("Erreur, tableau plein");
            return 0.0;
        }

        Prestation prest = new PrestationIntensive(categorie, typeTache);

        double prix = prest.nettoyage(tabTarifs);
        prix = Math.round(prix * 100) / 100.0;

        int numDepot = nbreDepots + 1;
        Depot nouveauDepot = new Depot(numDepot, client, prest, prix, java.time.LocalDateTime.now());

        tabDepots[nbreDepots] = nouveauDepot;
        nbreDepots++;

        return prix;
    }

    public void versFichierClients() throws IOException {

        FileWriter fw = new FileWriter(FICH_CLIENTS);
        for (int i = 0; i < nbreClients; i++) {
            String a = tabClients[i].versFichier();
            fw.write(a + System.lineSeparator());
        }
        fw.close();
    }

    public void depuisFichierClients() throws FileNotFoundException, IOException {
        FileReader fr = new FileReader(FICH_CLIENTS);
        BufferedReader br = new BufferedReader(fr);
        String line = br.readLine();
        nbreClients = 0;
        while (line != null) {
            String[] b = line.split(" : ");
            Client c1 = null;
            if (b.length == 2) {
                c1 = new Client(b[0], b[1]);
            } else {
                c1 = new Client(b[0], b[1], b[2]);
            }
            line = br.readLine();
            tabClients[nbreClients] = c1;
            nbreClients++;
        }
        fr.close();
    }

    public void versFichierDepots() throws IOException {
        FileWriter fw = new FileWriter(FICH_DEPOTS);
        for (int i = 0; i < nbreDepots; i++) {
            String a = tabDepots[i].versFichier();
            fw.write(a + System.lineSeparator());
        }
        fw.close();
    }

    public void depuisFichierDepots() throws FileNotFoundException, IOException {
        java.io.File fichier = new java.io.File("FichierDepots.txt");
        if (!fichier.exists()) {
            return;
        }

        FileReader fr = new FileReader(fichier);
        BufferedReader br = new BufferedReader(fr);
        nbreDepots = 0;

        String ligne1 = br.readLine();
        while (ligne1 != null) {
            String[] l1 = ligne1.split(" : ");
            String[] l2 = br.readLine().split(" : ");
            String[] l3 = br.readLine().split(" : ");

            Client client = rechercher(l2[0], l2[1]);
            char categorie = l3[0].charAt(0);

            ligne1 = br.readLine();
        }
        br.close();
        fr.close();
    }

    public void deposer() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nom du client: ");
        String nom = sc.nextLine();
        System.out.print("Numéro de téléphone: ");
        String tel = sc.nextLine();

        Client client = rechercher(nom, tel);
        if (client == null) {
            System.out.println("Nouveau client. Entrez l'email: ");
            String email = sc.nextLine();
            if (email.isBlank()) {
                client = ajouter(nom, tel);
            } else {
                client = ajouter(nom, tel, email);
            }
            if (client == null) {
                return;
            }

        }

        String choix;
        do {
            System.out.println("Choisissez le type de prestation: ");
            System.out.println("1. Express");
            System.out.println("2. Standard");
            System.out.println("3. Intensive");
            System.out.println("0. Terminer");
            choix = sc.nextLine();

            if (choix.equals("1") || choix.equals("2") || choix.equals("3")) {
                System.out.print("Catégorie du vêtement (A, B ou C): ");
                char categorie = sc.nextLine().charAt(0);
                double prix;

                if (choix.equals("1")) {
                    System.out.print("Repassage (o/n): ");
                    boolean repassage = sc.nextLine().equals("o");
                    prix = ajouter(client, categorie, repassage);
                } else if (choix.equals("2")) {
                    prix = ajouter(client, categorie);
                } else {
                    System.out.print("Type de tache (1 : sueur, 2 : vin, 3 : graisse, 4 : encre): ");
                    int tache = Integer.valueOf(sc.nextLine());
                    prix = ajouter(client, categorie, tache);
                }
                System.out.println("Prix : " + prix + " EUR");
            }
        } while (!choix.equals("0"));
    }

    public void retirer() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nom du client: ");
        String nom = sc.nextLine();
        System.out.print("Numéro de téléphone: ");
        String tel = sc.nextLine();

        Client client = rechercher(nom, tel);
        if (client == null) {
            System.out.println("Client inconnu.");
            return;
        }

        int nb = 0;
        double total = 0.0;
        System.out.println("Vêtements à récupérer :");
        for (int i = 0; i < nbreDepots; i++) {
            Depot d = tabDepots[i];
            if (d.getClient() == client && d.getDateR() == null) {
                System.out.println(d);
                d.retirer();
                total += d.getPrix();
                nb++;
            }
        }

        if (nb == 0) {
            System.out.println("Aucun vêtement à récupérer pour ce client.");
        } else {
            total = Math.round(total * 100) / 100.0;
            System.out.println(nb + " vêtement(s) récupéré(s). Total : " + total + " EUR");
        }
    }

    public void lister(LocalDate dateD) {
        System.out.println("Dépôts du " + dateD);
        boolean trouve = false;

        for (int i = 0; i < nbreDepots; i++) {

            if (tabDepots[i].getDateD().toLocalDate().equals(dateD)) {
                System.out.println(tabDepots[i]);
                trouve = true;
            }
        }

        if (!trouve) {
            System.out.println("Aucun dépot trouvé pour cette date.");
        }
    }

    public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin) {
        System.out.println("Dépôts de " + nom + " du " + dateDeb + " au " + dateFin);
        boolean trouve = false;

        for (int i = 0; i < nbreDepots; i++) {

            boolean bonClient = tabDepots[i].getClient().getNom().equalsIgnoreCase(nom)
                    && tabDepots[i].getClient().getTel().equals(tel);

            if (bonClient) {
                LocalDate dateDepot = tabDepots[i].getDateD().toLocalDate();

                boolean apresDebut = dateDepot.isAfter(dateDeb) || dateDepot.equals(dateDeb);
                boolean avantFin = dateDepot.isBefore(dateFin) || dateDepot.equals(dateFin);

                if (apresDebut && avantFin) {
                    System.out.println(tabDepots[i]);
                    trouve = true;
                }
            }
        }

        if (!trouve) {
            System.out.println("Aucun dépôt trouvé pour ce client dans cette période.");
        }

        if (!trouve) {
            System.out.println("Aucun dépôt trouvé pour ce client dans cette période.");
        }
    }
}
