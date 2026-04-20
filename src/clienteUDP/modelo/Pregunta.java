package clienteUDP.modelo;

import java.util.List;

public class Pregunta {

    private final String id;
    private final String enunciado;
    private final List<String> opciones;

    public Pregunta(String id, String enunciado, List<String> opciones) {
        this.id = id;
        this.enunciado = enunciado;
        this.opciones = opciones;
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
}
