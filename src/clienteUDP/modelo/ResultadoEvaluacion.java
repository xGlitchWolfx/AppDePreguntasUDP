package clienteUDP.modelo;

import java.util.List;

public class ResultadoEvaluacion {

    private final List<String> resultadosPorPregunta;
    private final String resumen;

    public ResultadoEvaluacion(List<String> resultadosPorPregunta, String resumen) {
        this.resultadosPorPregunta = resultadosPorPregunta;
        this.resumen = resumen;
    }

    public List<String> getResultadosPorPregunta() {
        return resultadosPorPregunta;
    }

    public String getResumen() {
        return resumen;
    }
}
