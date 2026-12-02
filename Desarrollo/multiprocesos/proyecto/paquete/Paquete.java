import java.util.List;

public class Paquete {
    int pID = 0;
    final String tamano   = List.of("PEQUEÑO", "MEDIANO", "GRANDE")
                                                 .get((int)Math.random()*4);
    final boolean urgente = List.of(true, false).get((int)Math.random()*2);
}