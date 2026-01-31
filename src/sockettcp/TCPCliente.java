
package sockettcp;
import java.io.*;
import java.net.*;


public class TCPCliente {
    public static void main(String[] args) throws IOException{
        Socket socket = new Socket("localhost",5000);
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        
        System.out.println("Hola Servidor de Auris");
        System.out.println("Servidor de Jesus responde: " + in.readLine());
        
        socket.close();
    }
    
}
