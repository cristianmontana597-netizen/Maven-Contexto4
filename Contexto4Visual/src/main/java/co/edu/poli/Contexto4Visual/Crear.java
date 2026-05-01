package co.edu.poli.Contexto4Visual;

import co.edu.poli.contexto4.modelo.Persona;
import co.edu.poli.contexto4.modelo.AstronautaEspecialista;
import co.edu.poli.contexto4.servicios.ImplementacionOperacionCRUD;
import co.edu.poli.contexto4.servicios.OperacionArchivo;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class Crear {

    // Vincular con los fx:id de Scene Builder
    @FXML private TextField crearNombre;
    @FXML private TextField crearID;
    @FXML private TextField crearEdad;
    @FXML private TextField crearPeso;
    @FXML private TextField crearAltura;

    private ImplementacionOperacionCRUD gestor = new ImplementacionOperacionCRUD();

    @FXML
    private void handleCrear() {
        try {
            // Captura
            String nom = crearNombre.getText();
            String id = crearID.getText();
            int ed = Integer.parseInt(crearEdad.getText());
            int pe = Integer.parseInt(crearPeso.getText());
            double al = Double.parseDouble(crearAltura.getText());

            // Instancia (Asegúrate de que los 10 parámetros coincidan con tu modelo)
            Persona nuevo = new AstronautaEspecialista(nom, id, ed, pe, al, 0, 0, 0.0, "Especialista");

            gestor.crear(nuevo);
            System.out.println("Objeto creado exitosamente: " + nom); // Ver en consola
            
            // Cerrar
            Stage stage = (Stage) crearNombre.getScene().getWindow();
            stage.close();

        } catch (Exception e) {
            System.err.println("ERROR AL CREAR: " + e.getMessage());
        }
    }

    @FXML
    private void handleRegresar() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) crearNombre.getScene().getWindow();
        stage.close();
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}