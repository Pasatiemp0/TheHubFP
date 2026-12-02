import java.net.MalformedURLException;
import java.net.URL;

public class caso_practico_2{
    public static void main(String[] args) {
        mostrarDatos("https://es.wikipedia.org/wiki/Alan_Turing");
        mostrarDatos("http://www.upv.es");
        mostrarDatos("ftp://ftp.acc.umu.es");

    }

    public static void mostrarDatos(String ruta) {
        URL url = null;
        try {
            url = new URL(ruta);
            
        } catch (Exception e) {
            System.out.println("Ruta no accesible.");
        }
        System.out.println(url);
        System.out.println(url.getProtocol());
        System.out.println(url.getHost());
        System.out.println(url.getPort());
        System.out.println(url.getFile());
        
    }
}