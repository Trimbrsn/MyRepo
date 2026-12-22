package tppressing;

/**
 *
 * @author trimb
 */
public class PrestationStandard extends Prestation {

    public PrestationStandard(char categorie) {
        super(categorie);
    }

    @Override
    public String toString() {
        return "Prestation standard: " + getCategorie();
    }

    @Override
    public double detachage(double[][] tabTarifs) {
        return tabTarifs[2][getIndiceCategorie()];
    }

    @Override
    public double repassage(double[][] tabTarifs) {
        return tabTarifs[3][getIndiceCategorie()];
    }

    @Override
    public String versFichier() {
        return "" + getCategorie();
    }
}
