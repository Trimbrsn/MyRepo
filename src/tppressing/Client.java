package tppressing;

/**
 *
 * @author trimb
 */
public class Client {

    private String nom;
    private String tel;
    private String email;

    public Client(String nom, String tel) {
        this(nom, tel, "");
    }

    public Client(String nom, String tel, String email) {
        this.nom = nom;
        this.tel = tel;
        this.email = email;
    }

    @Override
    public String toString() {
        return "nom: " + nom + " tel: " + tel + " email: " + email;

    }

    public boolean placerApres(Client autre) {

        int comparaison = this.nom.compareTo(autre.nom);

        if (comparaison > 0) {
            return true;
        } else if (comparaison < 0) {
            return false;
        } else {
            return this.tel.compareTo(autre.tel) > 0;
        }
    }

    public String versFichier() {
        String info = nom + " : " + tel;
        if (email != null && !email.equals("")) {
            info += " : " + email;
        }
        return info;
    }

    public String getNom() {
        return nom;
    }

    public String getTel() {
        return tel;
    }

}
