package tppressing;

/**
 *
 * @author trimb
 */
import java.time.LocalDateTime;

public class Depot {

    private int num;
    private Client client;
    private Prestation prest;
    private double prix;
    private LocalDateTime dateD;
    private LocalDateTime dateR;

    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD) {

        this.num = num;
        this.client = client;
        this.prest = prest;
        this.prix = prix;
        this.dateD = dateD;
        this.dateR = null;
    }

    @Override

    public String toString() {
        return "Depot (num= " + num + ", client=" + client + ", prest=" + prest + ", prix=" + prix + ", dateD=" + dateD + ", dateR=" + dateR + ")";
    }

    public void retirer() {
        this.dateR = java.time.LocalDateTime.now();
    }

    public Client getClient() {
        return this.client;
    }

    public double getPrix() {
        return this.prix;
    }

    public LocalDateTime getDateD() {
        return this.dateD;
    }

    public LocalDateTime getDateR() {
        return this.dateR;
    }

    public void setDateR(LocalDateTime dateR) {
        this.dateR = dateR;
    }

    public int getNum() {
        return this.num;
    }

    public String versFichier() {
        String ligne1 = num + " : " + dateD.toString().substring(0, 16);
        if (dateR != null) {
            ligne1 += " : " + dateR.toString().substring(0, 16);
        }
        String ligne2 = client.getNom() + " : " + client.getTel();
        String ligne3 = prest.versFichier() + " : " + prix;

        return ligne1 + "\n" + ligne2 + "\n" + ligne3;
    }
}