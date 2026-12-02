/**
 * @author: Jiandong Yao(Alejandro)
 * Reto 2. Simulador de cajeros de supermercado
 */

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class reto2 {
    
    /**
     * Una {@linkplain BlockingQueue} cola de bloqueo con límite opcional basada en
     * nodos enlazados.
     * 
     * @param generador Crear el hilo de generador para autogenerar Clientes.
     */
    public static void main(String[] args) throws InterruptedException {
        int totalClientes = 6;
        BlockingQueue<Cliente> cola = new LinkedBlockingQueue<>();
        
        Thread generador = new Thread(() -> {
            try {
                for (int cID = 1; cID <= totalClientes; cID++) {
                    Cliente cliente = new Cliente(cID);
                    System.out.println(cliente);
                    cola.put(cliente);

                    if (cID < totalClientes) {
                        Thread.sleep((int) (Math.random() * 5001) + 2500);
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } 
        });

        Cajero cajero1 = new Cajero("[Cajero 1]", cola, generador);
        Cajero cajero2 = new Cajero("[Cajero 2]", cola, generador);

        generador.start();
        cajero1.start();
        cajero2.start();

        generador.join();
        cajero1.join();
        cajero2.join();

        int    totalAtendidos = cajero1.clientesAtendidos + cajero2.clientesAtendidos;
        long   esperaTotal    = cajero1.esperaTotal + cajero2.esperaTotal;
        double esperaMedia    = esperaTotal / (double) totalAtendidos / 1_000_000.0;

        System.out.println("\n—————— Estadísticas finales ——————");
        System.out.printf("Tiempo medio de espera en cola: %.2f ms%n", esperaMedia);

        if (cajero1.clientesAtendidos == cajero2.clientesAtendidos) {
            System.out.printf("No hay cajero más rápido(empate). Clientes atendidos por cajero: %d%n",
                    cajero1.clientesAtendidos);
        } else {
            Cajero masRapido = cajero1.clientesAtendidos > cajero2.clientesAtendidos ? cajero1 : cajero2;
            System.out.printf("Cajero más rápido: %s. Clientes atendidos: %d%n",
                    masRapido.getName(), masRapido.clientesAtendidos);
        }

        Cajero mayorEspera = cajero1.esperaMaxima >= cajero2.esperaMaxima ? cajero1 : cajero2;
        System.out.printf("Cliente con mayor espera en cola: Cliente %d (%.2f ms)%n",
                mayorEspera.idClienteMayorEspera, mayorEspera.esperaMaxima / 1_000_000.0);
    }
}
