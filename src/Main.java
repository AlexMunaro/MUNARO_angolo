import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public static void main(String[] args) {

    int[] U = {3, 4, 1};
    int[] V = {2, -1, 5};

    // Controllo dimensioni
    if (U.length != V.length) {
        System.out.println("I vettori devono avere la stessa dimensione.");
        return;
    }

    ExecutorService executor = Executors.newFixedThreadPool(3);

    // Creazione dei 3 task asincroni
    Future<Integer> futuroProdotto   = executor.submit(new ProdottoScalare(U, V));
    Future<Double> futuroModuloU     = executor.submit(new ModuloVettore(U));
    Future<Double> futuroModuloV     = executor.submit(new ModuloVettore(V));

    try {
        // Attesa dei risultati
        int prodotto = futuroProdotto.get();
        double moduloU = futuroModuloU.get();
        double moduloV = futuroModuloV.get();

        // Applicazione formula
        double cosAlpha = prodotto / (moduloU * moduloV);
        double angolo = Math.toDegrees(Math.acos(cosAlpha));

        System.out.println("Prodotto scalare: " + prodotto);
        System.out.println("Modulo di U: " + moduloU);
        System.out.println("Modulo di V: " + moduloV);
        System.out.println("cos(alpha): " + cosAlpha);
        System.out.println("Angolo (gradi): " + angolo);

    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        executor.shutdown();
    }
}