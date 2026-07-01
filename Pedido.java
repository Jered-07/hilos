import java.time.LocalTime;

public class Pedido implements Runnable {

    private int numPedido;

    public Pedido(int numPedido) {
        this.numPedido = numPedido;
    }



    @Override
    public void run() {
        try {
            LocalTime inicio = LocalTime.now().withNano(0);

            System.out.println("Pedido # " + numPedido + " iniciado a las: " + inicio + " por: "+ Thread.currentThread().getName());

            Thread.sleep(3000);

            LocalTime fin = LocalTime.now().withNano(0);

            System.out.println("Pedido # " + numPedido + " finalizado a las: " + fin);

        } catch (Exception e) {
            System.out.println("Hubo un error en la realizacion de pedidos");
        }
    }

   
}
