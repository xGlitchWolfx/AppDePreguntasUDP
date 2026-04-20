package serverUDP.clases;

import serverUDP.logica.BancoPreguntas;
import serverUDP.logica.ProcesadorCuestionario;
import serverUDP.modelo.Pregunta;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class ServidorUDPMain {

    private static final int PUERTO = 5000;

    public static void main(String[] args) {
        BancoPreguntas bancoPreguntas = new BancoPreguntas();
        ProcesadorCuestionario procesador = new ProcesadorCuestionario(bancoPreguntas.obtenerPreguntas());

        System.out.println("Servidor UDP iniciado en el puerto " + PUERTO);

        try (DatagramSocket socket = new DatagramSocket(PUERTO)) {
            while (true) {
                byte[] bufferRecepcion = new byte[4096];
                DatagramPacket paqueteRecepcion = new DatagramPacket(bufferRecepcion, bufferRecepcion.length);
                socket.receive(paqueteRecepcion);

                String mensaje = new String(
                        paqueteRecepcion.getData(),
                        0,
                        paqueteRecepcion.getLength(),
                        StandardCharsets.UTF_8
                );

                String respuesta = procesarMensaje(mensaje, bancoPreguntas.obtenerPreguntas(), procesador);
                byte[] bufferEnvio = respuesta.getBytes(StandardCharsets.UTF_8);

                DatagramPacket paqueteEnvio = new DatagramPacket(
                        bufferEnvio,
                        bufferEnvio.length,
                        paqueteRecepcion.getAddress(),
                        paqueteRecepcion.getPort()
                );
                socket.send(paqueteEnvio);
            }
        } catch (IOException e) {
            System.out.println("Error en el servidor UDP: " + e.getMessage());
        }
    }

    private static String procesarMensaje(String mensaje, List<Pregunta> preguntas, ProcesadorCuestionario procesador) {
        if ("OBTENER_PREGUNTAS".equalsIgnoreCase(mensaje)) {
            return construirMensajePreguntas(preguntas);
        }

        if (mensaje.startsWith("ENVIAR_RESPUESTAS")) {
            return procesador.evaluarRespuestas(mensaje);
        }

        return "ERROR|Solicitud no reconocida";
    }

    private static String construirMensajePreguntas(List<Pregunta> preguntas) {
        StringBuilder builder = new StringBuilder("PREGUNTAS");
        for (Pregunta pregunta : preguntas) {
            builder.append("#")
                    .append(pregunta.getId())
                    .append("|")
                    .append(pregunta.getEnunciado())
                    .append("|")
                    .append(String.join(";", pregunta.getOpciones()));
        }
        return builder.toString();
    }
}
