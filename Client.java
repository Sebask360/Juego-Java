import java.io.*;
import java.net.*;
import java.util.Random;

public class Client {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 5000;

        try (Socket socket = new Socket(host, port)) {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

       
            Thread generador = new Thread(() -> {
                Random random = new Random();
                try {
                    for (int i = 0; i < 10; i++) {
                        int numero = random.nextInt(10) + 1;
                        System.out.println("Cliente genera: " + numero);
                        salida.println(numero);
                        Thread.sleep(1000);
                    }
                    salida.println("terminar");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });

            generador.start();

        
            String respuesta;
            while ((respuesta = entrada.readLine()) != null) {
                System.out.println("Servidor dice: " + respuesta);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
