import java.util.concurrent.Callable;

public class ModuloVettore implements Callable<Double> {
    private final int[] vettore;

    ModuloVettore(int[] vettore) {
        this.vettore = vettore;
    }

    @Override
    public Double call() {
        double somma = 0;
        for (int x : vettore) {
            somma += x * x;
        }
        return Math.sqrt(somma);
    }
}