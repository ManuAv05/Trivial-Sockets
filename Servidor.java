package TriviaNoIA;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.util.ArrayList;

public class Servidor {

    private static ArrayList<ClienteHandler> clientes = new ArrayList<ClienteHandler>();
    private static final int MAX_JUGADORES = 10;
    private static final int PUERTO = 5000;
    private static boolean aceptandoJugadores = true;

    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(PUERTO);
            System.out.println("Servidor de Trivia iniciado en el puerto " + PUERTO);
            System.out.println("Esperando jugadores (maximo " + MAX_JUGADORES + ")...");
            System.out.println("Escribe START en el servidor para comenzar la partida.\n");

            Thread hiloConexiones = new HiloConexiones(server);
            hiloConexiones.start();

            BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
            while (true) {
                String comando = teclado.readLine();
                if (comando != null && comando.trim().equalsIgnoreCase("START")) {
                    if (clientes.size() == 0) {
                        System.out.println("No hay jugadores conectados. Espera a que se conecte al menos uno.");
                    } else {
                        aceptandoJugadores = false;
                        System.out.println("Cerrando admision de jugadores...");
                        break;
                    }
                } else {
                    System.out.println("Comando no reconocido. Escribe START para iniciar la partida.");
                }
            }

            GameManager gm = new GameManager(clientes);
            gm.iniciarPartida();

            System.out.println("\nPartida finalizada. Cerrando servidor...");
            server.close();

        } catch (Exception e) {
            System.out.println("Error en el servidor: " + e.getMessage());
        }
    }

    public static boolean isAceptandoJugadores() {
        return aceptandoJugadores;
    }

    public static ArrayList<ClienteHandler> getClientes() {
        return clientes;
    }

    public static int getMaxJugadores() {
        return MAX_JUGADORES;
    }
}
