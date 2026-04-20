package clienteUDP.clases;

import clienteUDP.modelo.Pregunta;
import clienteUDP.modelo.ResultadoEvaluacion;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ClienteUDPControlador {

    @FXML
    private VBox contenedorPreguntas;

    @FXML
    private Label lblEstado;

    @FXML
    private Label lblResultado;

    @FXML
    private Button btnEnviar;

    private final ServicioUDPCliente servicioUDPCliente = new ServicioUDPCliente();
    private final List<Pregunta> preguntas = new ArrayList<>();
    private final List<ComboBox<String>> combos = new ArrayList<>();

    @FXML
    public void initialize() {
        btnEnviar.setDisable(true);
    }

    @FXML
    private void cargarPreguntas() {
        try {
            preguntas.clear();
            preguntas.addAll(servicioUDPCliente.obtenerPreguntas());
            construirVistaPreguntas();
            lblEstado.setText("Preguntas cargadas desde el servidor.");
            lblResultado.setText("");
            btnEnviar.setDisable(preguntas.isEmpty());
        } catch (IOException e) {
            lblEstado.setText("No se pudo conectar al servidor UDP.");
            lblResultado.setText("");
            contenedorPreguntas.getChildren().clear();
            btnEnviar.setDisable(true);
        }
    }

    @FXML
    private void enviarRespuestas() {
        try {
            List<Integer> respuestas = new ArrayList<>();
            for (ComboBox<String> combo : combos) {
                respuestas.add(combo.getSelectionModel().getSelectedIndex());
            }

            ResultadoEvaluacion resultado = servicioUDPCliente.enviarRespuestas(respuestas);
            mostrarResultado(resultado);
            lblEstado.setText("Cuestionario enviado y validado.");
        } catch (IOException e) {
            lblEstado.setText("Error al enviar las respuestas.");
            lblResultado.setText("");
        }
    }

    private void construirVistaPreguntas() {
        contenedorPreguntas.getChildren().clear();
        combos.clear();

        for (Pregunta pregunta : preguntas) {
            Label titulo = new Label(pregunta.getEnunciado());
            titulo.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

            ComboBox<String> comboOpciones = new ComboBox<>();
            comboOpciones.getItems().addAll(pregunta.getOpciones());
            comboOpciones.setPromptText("Seleccione una respuesta");
            comboOpciones.setMaxWidth(Double.MAX_VALUE);

            VBox bloque = new VBox(8, titulo, comboOpciones);
            bloque.setStyle("-fx-padding: 10; -fx-border-color: #d0d0d0; -fx-border-radius: 6;");

            combos.add(comboOpciones);
            contenedorPreguntas.getChildren().add(bloque);
        }
    }

    private void mostrarResultado(ResultadoEvaluacion resultado) {
        StringBuilder texto = new StringBuilder();
        for (int i = 0; i < resultado.getResultadosPorPregunta().size(); i++) {
            texto.append("Pregunta ")
                    .append(i + 1)
                    .append(": ")
                    .append(resultado.getResultadosPorPregunta().get(i))
                    .append("\n");
        }
        texto.append("Puntaje final: ").append(resultado.getResumen());
        lblResultado.setText(texto.toString());
    }
}
