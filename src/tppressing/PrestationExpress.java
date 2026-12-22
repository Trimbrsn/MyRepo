package tppressing;

/**
 *
 * @author trimb
 */
public class PrestationExpress extends Prestation {

    private boolean repassage;

    public PrestationExpress(char categorie, boolean repassage) {
        super(categorie);
        this.repassage = repassage;
    }

    @Override
    public String toString() {
        return "Repassage: " + this.repassage;

    }

    @Override
    public double repassage(double[][] tabTarifs) {
        if (repassage) {
            return tabTarifs[3][getIndiceCategorie()];
        }
        return 0.0;
    }

    @Override
    public double nettoyage(double[][] tabTarifs) {
        return lavage(tabTarifs) + sechage(tabTarifs) + repassage(tabTarifs);
    }

    @Override
    public String versFichier() {
        return getCategorie() + " : " + repassage;
    }
}
