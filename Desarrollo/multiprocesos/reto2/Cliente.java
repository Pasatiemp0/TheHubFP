public class Cliente {
    final int cID;
    final int numeroProducto = (int)(Math.random()*16)+5;
    final int tiempo         = (int)(Math.random()*5001) + 2500;
    String estado            = "esperando"; //esperando, siendo atendido, finalizado

    public Cliente(int cID){
        this.cID = cID;
        
    }

    @Override
    public String toString() {
        return String.format("[Cliente %d] entra en la cola con %d productos. Esta %s.",
                cID, numeroProducto, estado);
    }
}
