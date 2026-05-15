import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Cliente { 

    public static void main(String[] args) {
        
        String host = "localhost"; // Direccion del servidor al que se conectara
        int puerto = 5000; // Puerto del servidor

        try (
            // Se conecta el servidor
            Socket socket = new Socket(host, puerto);

            // Flujo de entrada: para recibir datos del servidor
            BufferedReader entrada = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

            // Flujo de salida: para enviar datos al servidor
            PrintWriter salida = new PrintWriter(
                socket.getOutputStream(),true);
            
            // Permite leer la entrada del usuario desde la consola
            Scanner scanner = new Scanner(System.in);
        ) {

            // Solicita al usuario que ingrese un mensaje 
            System.out.println("Bienvenido");
            System.out.println("Ingrese 'Hora' o 'Fecha'");
            String mensaje = scanner.nextLine();

            // Envia el mensaje al servidor 
            salida.println(mensaje);

            // Recibe la respuesta del servidir y muestra en la consola
            String respuesta = entrada.readLine();

            System.out.println("Respuesta del servidor: " + respuesta);
        } catch (IOException e ) {
            e.printStackTrace();
        }
    }
}