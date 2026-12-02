package Desarrollo.multiprocesos.U05;

import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;

public class u05 {

    public static void main(String[] args) throws UnknownHostException, SocketException {
        try {
            String tu_companyero="192.168.10.134";
            String web="www.wikipedia.org";
            InetAddress yo=InetAddress.getLocalHost();

            System.out.println("Yo soy " + yo.getHostName());
            System.out.println("Mi direccion es " + yo.getHostAddress());
            InetAddress companyero=InetAddress.getByName(tu_companyero);
            InetAddress wikipedia=InetAddress.getByName(web);
            if(companyero.isReachable(3000)) System.out.println("Llego sin problemas al companyero " + companyero);
            if (wikipedia.isReachable(3000)) System.out.println("Llego sin problema a wikipedia " + wikipedia);
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
    
}
