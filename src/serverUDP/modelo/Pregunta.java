package serverUDP.modelo;

import java.util.List;

public class Pregunta {

    private final String id;
    private final String enunciado;
    private final List<String> opciones;
    private final int respuestaCorrecta;

    public Pregunta(String id, String enunciado, List<String> opciones, int respuestaCorrecta) {
        this.id = id;
        this.enunciado = enunciado;
        this.opciones = opciones;
        this.respuestaCorrecta = respuestaCorrecta;
    }

    public String getId() {
        return id;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public List<String> getOpciones() {
        return opciones;
    }

    public int getRespuestaCorrecta() {
        return respuestaCorrecta;
    }
}
