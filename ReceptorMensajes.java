package TriviaNoIA;

import java.io.BufferedReader;
import java.io.IOException;

public class ReceptorMensajes extends Thread {
    private BufferedReader in;

    public ReceptorMensajes(BufferedReader in) {
        this.in = in;
    }

    @Override
    public void run() {
        try {
            String mensaje;
            while ((mensaje = in.readLine()) != null) {
                System.out.println(mensaje);
            }
        } catch (IOException e) {
            System.out.println("Conexion con el servidor perdida");
        }
    }
}
