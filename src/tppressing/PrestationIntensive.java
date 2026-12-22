package tppressing;

/**
 *
 * @author trimb
 */
public class PrestationIntensive extends PrestationStandard {

    private int typeTache;
    private static final double[] MAJORATIONS = {0.1, 0.2, 0.3, 0.4};

    public PrestationIntensive(char categorie, int typeTache) {
        super(categorie);
        this.typeTache = typeTache;
    }

    @Override
    public String toString() {
        return super.toString() + ", type de tache: " + this.typeTache;
    }

    @Override
    public double lavage(double[][] tabTarifs) {
        double prixBase = super.lavage(tabTarifs);
        if (typeTache >= 1 && typeTache <= 4) {
            return prixBase * (1 + MAJORATIONS[typeTache - 1]);
        }
        return prixBase;
    }

    @Override
    public double detachage(double[][] tabTarifs) {
        double prixBase = super.detachage(tabTarifs);
        if (typeTache >= 1 && typeTache <= 4) {
            return prixBase * (1 + MAJORATIONS[typeTache - 1]);
        }
        return prixBase;
    }

    @Override
    public String versFichier() {
        return getCategorie() + " : " + typeTache;
    }
}
