package serverUDP.logica;

import serverUDP.modelo.Pregunta;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BancoPreguntas {

    public List<Pregunta> obtenerPreguntas() {
        List<Pregunta> preguntas = new ArrayList<>();

        preguntas.add(new Pregunta(
                "1",
                "Que metodologia organiza el trabajo en sprint cortos?",
                Arrays.asList("Cascada", "Scrum", "Modelo V", "Espiral"),
                1
        ));

        preguntas.add(new Pregunta(
                "2",
                "Cual principio busca ocultar datos internos de una clase?",
                Arrays.asList("Herencia", "Polimorfismo", "Encapsulamiento", "Sobrecarga"),
                2
        ));

        preguntas.add(new Pregunta(
                "3",
                "Que documento suele describir requisitos funcionales del sistema?",
                Arrays.asList("Manual de usuario", "Especificacion de requisitos", "Diagrama de red", "Plan de pruebas"),
                1
        ));

        return preguntas;
    }
}
