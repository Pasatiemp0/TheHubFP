import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

public class Cajero extends Thread {
    private final BlockingQueue<Cliente> cola;
    Thread generador;

    int  clientesAtendidos    = 0;
    long esperaTotal          = 0;
    long esperaMaxima         = -1;
    int  idClienteMayorEspera = 0;

    /**
     * @param nombre    heredado de {@linkplain Tread} para guardar el ID de cajeros.
     * @param generador deja transmitir la señal si está finalizado la generación.
     */
    public Cajero(String nombre, BlockingQueue<Cliente> cola, Thread generador) {
        super(nombre);
        this.cola = cola;
        this.generador = generador;
        
    }

    @Override
    public void run() {
        try {
            while (generador.isAlive()||!cola.isEmpty()) {
                Cliente cliente = cola.poll(7500, TimeUnit.MILLISECONDS);
                if (cliente == null) {
                    continue;
                }
                cliente.estado = "siendo atendido";
                System.out.printf("%s empieza a atender al Cliente %d (%d productos). El cliente esta %s.%n",
                        getName(), cliente.cID, cliente.numeroProducto, cliente.estado);

                Thread.sleep(cliente.tiempo);

                cliente.estado = "finalizado";
                clientesAtendidos++;
                esperaTotal += cliente.tiempo;
                if (cliente.tiempo > esperaMaxima) {
                    esperaMaxima = cliente.tiempo;
                    idClienteMayorEspera = cliente.cID;
                }

                System.out.printf("%s ha terminado con Cliente %d. Ha tardado %d ms. El cliente ha %s. "
                                + "Quedan %d clientes por atender en la cola.%n",
                        getName(), cliente.cID, cliente.tiempo, cliente.estado, cola.size());
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
