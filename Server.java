import java.io.*;
import java.net.*;
import java.util.Random;

public class Server {
    public static void main(String[] args) {
        int port = 5000;
        int desaciertosSeguidos = 0;
        int aciertos = 0;
        int fallos = 0;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Servidor iniciado. Esperando conexión...");

            Socket socket = serverSocket.accept();
            System.out.println("Cliente conectado.");

            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

            Random random = new Random();
            String mensaje;

            while ((mensaje = entrada.readLine()) != null) {
                if (mensaje.equalsIgnoreCase("terminar")) {
                    System.out.println("El cliente terminó la partida.");
                    break;
                }

                int numeroCliente = Integer.parseInt(mensaje);
                int intentoServidor = random.nextInt(10) + 1; 

                System.out.println("Cliente envió: " + numeroCliente + " | Servidor intenta: " + intentoServidor);

                if (numeroCliente == intentoServidor) {
                    aciertos++;
                    desaciertosSeguidos = 0; 
                    salida.println("Servidor acertó el número: " + intentoServidor);
                } else {
                    fallos++;
                    desaciertosSeguidos++;
                    salida.println("Servidor falló. Intentó con: " + intentoServidor);

                    if (desaciertosSeguidos == 3) {
                        salida.println("Perdiste: 3 fallos seguidos.");
                        break;
                    }
                }
            }

            System.out.println("\nResumen del juego:");
            System.out.println("Aciertos: " + aciertos);
            System.out.println("Fallos: " + fallos);

            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
