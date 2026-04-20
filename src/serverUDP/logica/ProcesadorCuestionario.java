package serverUDP.logica;

import serverUDP.modelo.Pregunta;

import java.util.ArrayList;
import java.util.List;

public class ProcesadorCuestionario {

    private final List<Pregunta> preguntas;

    public ProcesadorCuestionario(List<Pregunta> preguntas) {
        this.preguntas = preguntas;
    }

    public String evaluarRespuestas(String mensaje) {
        String[] partes = mensaje.split("\\|");
        List<String> resultados = new ArrayList<>();
        int correctas = 0;

        for (int i = 0; i < preguntas.size(); i++) {
            int respuestaCliente = -1;
            if (i + 1 < partes.length) {
                respuestaCliente = Integer.parseInt(partes[i + 1]);
            }

            if (respuestaCliente == preguntas.get(i).getRespuestaCorrecta()) {
                resultados.add("Correcta");
                correctas++;
            } else {
                resultados.add("Incorrecta");
            }
        }

        return "RESULTADO|" + String.join(";", resultados) + "|" + correctas + "/" + preguntas.size();
    }
}
