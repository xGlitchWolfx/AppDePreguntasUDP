package clienteUDP.clases;

import clienteUDP.modelo.Pregunta;
import clienteUDP.modelo.ResultadoEvaluacion;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ServicioUDPCliente {

    private static final String HOST = "127.0.0.1";
    private static final int PUERTO = 5000;

    public List<Pregunta> obtenerPreguntas() throws IOException {
        String respuesta = enviarYRecibir("OBTENER_PREGUNTAS");
        return parsearPreguntas(respuesta);
    }

    public ResultadoEvaluacion enviarRespuestas(List<Integer> respuestas) throws IOException {
        StringBuilder mensaje = new StringBuilder("ENVIAR_RESPUESTAS");
        for (Integer respuesta : respuestas) {
            mensaje.append("|").append(respuesta == null ? -1 : respuesta);
        }

        String respuesta = enviarYRecibir(mensaje.toString());
        return parsearResultado(respuesta);
    }

    private String enviarYRecibir(String mensaje) throws IOException {
        try (DatagramSocket socket = new DatagramSocket()) {
            byte[] bufferEnvio = mensaje.getBytes(StandardCharsets.UTF_8);
            DatagramPacket paqueteEnvio = new DatagramPacket(
                    bufferEnvio,
                    bufferEnvio.length,
                    InetAddress.getByName(HOST),
                    PUERTO
            );
            socket.send(paqueteEnvio);

            byte[] bufferRecepcion = new byte[4096];
            DatagramPacket paqueteRecepcion = new DatagramPacket(bufferRecepcion, bufferRecepcion.length);
            socket.receive(paqueteRecepcion);

            return new String(paqueteRecepcion.getData(), 0, paqueteRecepcion.getLength(), StandardCharsets.UTF_8);
        }
    }

    private List<Pregunta> parsearPreguntas(String mensaje) {
        List<Pregunta> lista = new ArrayList<>();
        if (!mensaje.startsWith("PREGUNTAS")) {
            return lista;
        }

        String[] bloques = mensaje.split("#");
        for (int i = 1; i < bloques.length; i++) {
            String[] partes = bloques[i].split("\\|");
            if (partes.length == 3) {
                List<String> opciones = Arrays.asList(partes[2].split(";"));
                lista.add(new Pregunta(partes[0], partes[1], opciones));
            }
        }
        return lista;
    }

    private ResultadoEvaluacion parsearResultado(String mensaje) {
        List<String> resultados = new ArrayList<>();
        String resumen = "0/0";

        if (!mensaje.startsWith("RESULTADO")) {
            return new ResultadoEvaluacion(resultados, resumen);
        }

        String[] partes = mensaje.split("\\|");
        if (partes.length >= 2) {
            resultados = Arrays.asList(partes[1].split(";"));
        }
        if (partes.length >= 3) {
            resumen = partes[2];
        }

        return new ResultadoEvaluacion(resultados, resumen);
    }
}
