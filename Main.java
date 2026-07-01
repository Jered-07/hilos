import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    
    public static void main(String[] args) {
        ExecutorService service = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 10; i++) {
            Pedido pedido = new Pedido(i);
            service.execute(pedido);
        }
        service.shutdown();
    }
}
