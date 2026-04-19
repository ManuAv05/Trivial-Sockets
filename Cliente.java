package TriviaNoIA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Cliente {

    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));

            ReceptorMensajes receptor = new ReceptorMensajes(in);
            receptor.start();

            System.out.println("Conectado al servidor de Trivia.");

            String linea;
            while ((linea = teclado.readLine()) != null) {
                out.println(linea);
            }

            socket.close();
        } catch (IOException e) {
            System.out.println("No se pudo conectar al servidor.");
        }
    }
}
