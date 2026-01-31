
package sockettcp;

import java.io.*;
import java.net.*;

public class TCPServer {
    public static void main  (String[] args)throws IOException{
      ServerSocket server = new ServerSocket(5000);
      System.out.println("Servidor TCP de Axel esperando conexion .......");
      Socket socket = server.accept();
      BufferedReader in = new  BufferedReader(new InputStreamReader(socket.getInputStream()));
      PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
      
      String mensaje = in.readLine();
      System.out.println("Cliente de Axel dice :"  +  mensaje);
       System.out.println("Respuesta del Servidor de Axel :Hola cliente" );
       
       socket.close();
       server.close();
        
    }
    
}
