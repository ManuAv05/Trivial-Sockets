package TriviaNoIA;

import java.util.ArrayList;

public class GameManager {
    private ArrayList<ClienteHandler> clientes;
    private static boolean rondaAbierta = false;
    private ArrayList<Pregunta> preguntas;

    public GameManager(ArrayList<ClienteHandler> clientes) {
        this.clientes = clientes;
        this.preguntas = new ArrayList<Pregunta>();
        cargarPreguntas();
    }

    private void cargarPreguntas() {
        preguntas.add(new Pregunta(
            "Que clase de Java se usa para crear un servidor que escuche conexiones TCP?",
            "Socket", "ServerSocket", "DatagramSocket", "URLConnection", "b"));

        preguntas.add(new Pregunta(
            "Que metodo de ServerSocket se utiliza para esperar y aceptar una conexion entrante?",
            "listen()", "wait()", "accept()", "connect()", "c"));

        preguntas.add(new Pregunta(
            "Que puerto es el predeterminado para el protocolo HTTP?",
            "21", "443", "8080", "80", "d"));

        preguntas.add(new Pregunta(
            "Cual es la diferencia principal entre TCP y UDP?",
            "TCP es mas rapido", "UDP garantiza la entrega", "TCP garantiza la entrega y el orden", "No hay diferencia", "c"));

        preguntas.add(new Pregunta(
            "Que clase se usa en Java para enviar datos por un socket mediante flujo de caracteres?",
            "DataOutputStream", "PrintWriter", "ObjectOutputStream", "FileWriter", "b"));
    }

    public void iniciarPartida() {
        try {
            enviarTodos("=== LA PARTIDA HA COMENZADO ===");
            System.out.println("Partida iniciada con " + clientes.size() + " jugadores");

            for (int i = 0; i < preguntas.size(); i++) {
                Pregunta p = preguntas.get(i);
                String textoPregunta = "\n--- Pregunta " + (i + 1) + " de " + preguntas.size() + " ---\n"
                    + p.getEnunciado() + "\n"
                    + "  a) " + p.getRespuestaA() + "\n"
                    + "  b) " + p.getRespuestaB() + "\n"
                    + "  c) " + p.getRespuestaC() + "\n"
                    + "  d) " + p.getRespuestaD() + "\n"
                    + "Responde con: RESPUESTA|letra (tienes 30 segundos)";

                enviarTodos(textoPregunta);
                System.out.println("Pregunta " + (i + 1) + " enviada");

                rondaAbierta = true;
                Thread.sleep(30000);
                rondaAbierta = false;

                enviarTodos("Tiempo agotado! Corrigiendo...");
                corregirRespuestas(p.getRespuestaCorrecta());
                mostrarRanking();
                limpiarRespuestas();
                Thread.sleep(3000);
            }

            enviarTodos("\n========== PARTIDA FINALIZADA ==========");
            mostrarRankingFinal();

        } catch (Exception e) {
            System.out.println("Error en la partida: " + e.getMessage());
        }
    }

    private void corregirRespuestas(String solucion) {
        for (int i = 0; i < clientes.size(); i++) {
            clientes.get(i).corregirRespuesta(solucion);
        }
    }

    private void limpiarRespuestas() {
        for (int i = 0; i < clientes.size(); i++) {
            clientes.get(i).limpiaRespuesta();
        }
    }

    private void enviarTodos(String msg) {
        for (int i = 0; i < clientes.size(); i++) {
            clientes.get(i).enviarMensaje(msg);
        }
    }

    private void mostrarRanking() {
        String ranking = "\n--- Ranking parcial ---";
        ArrayList<ClienteHandler> ordenados = ordenarPorPuntos();
        for (int i = 0; i < ordenados.size(); i++) {
            ClienteHandler cl = ordenados.get(i);
            ranking += "\n  " + (i + 1) + ". " + cl.getNick() + " - " + cl.getPuntos() + " pts";
        }
        ranking += "\n-----------------------";
        enviarTodos(ranking);
        System.out.println(ranking);
    }

    private void mostrarRankingFinal() {
        String ranking = "\n======= RANKING FINAL =======";
        ArrayList<ClienteHandler> ordenados = ordenarPorPuntos();
        for (int i = 0; i < ordenados.size(); i++) {
            ClienteHandler cl = ordenados.get(i);
            ranking += "\n  " + (i + 1) + ". " + cl.getNick() + " - " + cl.getPuntos() + " pts";
        }
        if (ordenados.size() > 0) {
            ranking += "\n\nGANADOR: " + ordenados.get(0).getNick()
                + " con " + ordenados.get(0).getPuntos() + " puntos!";
        }
        ranking += "\n=============================";
        enviarTodos(ranking);
        System.out.println(ranking);
    }

    private ArrayList<ClienteHandler> ordenarPorPuntos() {
        ArrayList<ClienteHandler> ordenados = new ArrayList<ClienteHandler>();
        for (int i = 0; i < clientes.size(); i++) {
            ordenados.add(clientes.get(i));
        }
        for (int i = 0; i < ordenados.size() - 1; i++) {
            for (int j = 0; j < ordenados.size() - 1 - i; j++) {
                if (ordenados.get(j).getPuntos() < ordenados.get(j + 1).getPuntos()) {
                    ClienteHandler temp = ordenados.get(j);
                    ordenados.set(j, ordenados.get(j + 1));
                    ordenados.set(j + 1, temp);
                }
            }
        }
        return ordenados;
    }

    public static boolean isRondaAbierta() {
        return rondaAbierta;
    }
}
