package TriviaNoIA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClienteHandler extends Thread {

    private Socket cliente;
    private String nick;
    private boolean haRespondido;
    private String respuestaActual;
    private int puntos;

    private BufferedReader in;
    private PrintWriter out;

    public ClienteHandler(Socket socket) throws Exception {
        this.cliente = socket;
        this.puntos = 0;
        this.haRespondido = false;
        this.respuestaActual = null;
        this.in = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
        this.out = new PrintWriter(cliente.getOutputStream(), true);
    }

    public void pedirNick() throws IOException {
        out.println("Introduce tu nick:");
        this.nick = in.readLine();
        if (nick == null || nick.trim().isEmpty()) {
            nick = "Jugador" + cliente.getPort();
        }
        out.println("Bienvenido " + nick + ". Esperando a que el administrador inicie la partida...");
        System.out.println("Jugador conectado: " + nick);
    }

    @Override
    public void run() {
        try {
            while (true) {
                String mensaje = in.readLine();
                if (mensaje == null) {
                    break;
                }

                if (mensaje.startsWith("RESPUESTA|")) {
                    if (GameManager.isRondaAbierta() && !haRespondido) {
                        String letra = mensaje.split("\\|")[1].trim();
                        this.respuestaActual = letra;
                        this.haRespondido = true;
                        out.println("Respuesta registrada.");
                    } else if (haRespondido) {
                        out.println("Ya has respondido a esta pregunta.");
                    } else {
                        out.println("No hay ninguna pregunta activa ahora mismo.");
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Se desconecto: " + nick);
        }
    }

    public void enviarMensaje(String msg) {
        out.println(msg);
    }

    public void limpiaRespuesta() {
        haRespondido = false;
        respuestaActual = null;
    }

    public void corregirRespuesta(String solucion) {
        if (respuestaActual != null && respuestaActual.equalsIgnoreCase(solucion)) {
            puntos++;
            enviarMensaje("Correcto! +1 punto");
        } else if (respuestaActual != null) {
            enviarMensaje("Incorrecto. La respuesta correcta era: " + solucion);
        } else {
            enviarMensaje("No respondiste a tiempo. La respuesta correcta era: " + solucion);
        }
    }

    public String getNick() {
        return nick;
    }

    public int getPuntos() {
        return puntos;
    }
}
