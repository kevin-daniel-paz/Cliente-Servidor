import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.Date;


public class Servidor {

    public static void main(String[] args) {
        
        int puerto = 5000;  // Puerto en donde el servidor escucha las conexiones

        try (ServerSocket serverSocket = new ServerSocket(puerto)) { 

            System.out.println("Servidor iniciado en el puerto: " + puerto);
            System.out.println("Esperando clientes");

            // Bucle infinito para aceptar conexiones de clientes

            while (true) {

                // Esperar hasta que un cliente se conecte
                Socket cliente = serverSocket.accept();
                System.out.println("Un cliente conectado.");

                // Se crea un nuevo hilo para manejar la conexion del cliente
                new ManejadorCliente(cliente).start();
            
            }

        } catch (IOException e) {
            e.printStackTrace(); //Muestra errores si ocurren durante la creacion del servidor o la aceptacion de conexiones

        }
    }
    
    // Clase interna que maneja cada cliente en un hilo independiente
    static class ManejadorCliente extends Thread {

        private Socket socket ;

        public ManejadorCliente(Socket socket) {
            this.socket = socket; // Se guarda la conexion del cliente
        }

        @Override
        public void run() {
            try (

                // Flujo de entrada: para recibir datos del cliente
                BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
                
                // Flujo de salida: para enviar datos al cliente;
                PrintWriter salida = new PrintWriter(
                    socket.getOutputStream(), true);
            ) {
                // Lee el mensaje enviado por el cliente 
                String mensaje = entrada.readLine();
                
                
                if (mensaje == null) { 
                    return;
                }
                
                System.out.println("Mensaje recibido del cliente: " + mensaje);
                
                String respuesta;
                
                // Procesa el mensaje recibido y genera una respuesta
                if (mensaje.equalsIgnoreCase("hora")) {

                    // Si el mensaje es "Hora", se obtiene la hora actual y se formatea
                    SimpleDateFormat formatoHora = new SimpleDateFormat("HH:mm:ss");
                    respuesta = "La hora actual es: " + formatoHora.format(new Date());

                } else if (mensaje.equalsIgnoreCase("fecha")) {

                    // Si el mensaje es "Fecha", se obtiene la fecha actual y se formatea
                    SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");
                    respuesta = "La fecha actual es: " + formatoFecha.format(new Date());

                } else { 

                    //Si el mensaje no es reconocido, se devuelve un mensaje de error
                    respuesta = "Comando no reconocido. Por favor, enviar 'hora' o 'fecha'";
                }

                // Envia la respuesta al cliente
                salida.println(respuesta);

                // Cierra la conxxion con el cliente despues de enviar la respuesta 
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }

        }
    } 
}