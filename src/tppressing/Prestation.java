package tppressing;

/**
 *
 * @author trimb
 */
public abstract class Prestation {

    private final char categorie;

    public Prestation(char categorie) {
        this.categorie = categorie;
    }

    @Override
    public String toString() {
        return "Prestation de categorie: " + this.categorie;
    }

    public char getCategorie() {
        return this.categorie;
    }

    protected int getIndiceCategorie() {
        if (this.categorie == 'B') {
            return 1;
        }
        if (this.categorie == 'C') {
            return 2;
        }
        return 0;
    }

    public double lavage(double[][] tabTarifs) {
        return tabTarifs[0][getIndiceCategorie()];
    }

    public double sechage(double[][] tabTarifs) {
        return tabTarifs[1][getIndiceCategorie()];
    }

    public double detachage(double[][] tabTarifs) {
        return 0.0;
    }

    public double repassage(double[][] tabTarifs) {
        return 0.0;
    }

    public double nettoyage(double[][] tabTarifs) {
        return lavage(tabTarifs) + sechage(tabTarifs) + detachage(tabTarifs) + repassage(tabTarifs);
    }

    public abstract String versFichier();
}