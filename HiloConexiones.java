package TriviaNoIA;

import java.net.ServerSocket;
import java.net.Socket;

public class HiloConexiones extends Thread {

    private ServerSocket server;

    public HiloConexiones(ServerSocket server) {
        this.server = server;
    }

    @Override
    public void run() {
        try {
            while (Servidor.isAceptandoJugadores()) {
                Socket socket = server.accept();
                if (!Servidor.isAceptandoJugadores()) {
                    socket.close();
                    break;
                }
                if (Servidor.getClientes().size() >= Servidor.getMaxJugadores()) {
                    socket.close();
                    System.out.println("Conexion rechazada: maximo de jugadores alcanzado.");
                } else {
                    ClienteHandler handler = new ClienteHandler(socket);
                    handler.pedirNick();
                    handler.start();
                    Servidor.getClientes().add(handler);
                    System.out.println("Jugadores conectados: " + Servidor.getClientes().size()
                        + "/" + Servidor.getMaxJugadores());
                }
            }
        } catch (Exception e) {
            if (Servidor.isAceptandoJugadores()) {
                System.out.println("Error aceptando conexiones: " + e.getMessage());
            }
        }
    }
}
