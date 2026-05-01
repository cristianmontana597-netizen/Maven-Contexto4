package co.edu.poli.Contexto4Visual;

import co.edu.poli.contexto4.modelo.Persona;
import co.edu.poli.contexto4.servicios.ImplementacionOperacionCRUD;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class Modificar {

    @FXML public TextField txtIdModificar;
    @FXML public TextField txtNuevoNombre;
    @FXML public TextField txtNuevoPeso;
    @FXML public TextField txtNuevaEdad;
    @FXML public TextArea txtResultadoModificar;

    private ImplementacionOperacionCRUD gestor = new ImplementacionOperacionCRUD();

    @FXML
    public void handleBuscar() {
        String id = txtIdModificar.getText();

        if (id == null || id.isEmpty()) {
            txtResultadoModificar.setText("SISTEMA: Por favor ingrese un ID para buscar.");
            return;
        }

        Persona encontrado = gestor.leer(id);

        if (encontrado != null) {
            txtResultadoModificar.setText("SISTEMA: Registro encontrado. Ingrese los nuevos valores y presione Modificar.");
        } else {
            txtResultadoModificar.setText("ERROR: No se encontró ningún registro con el ID: " + id);
        }
    }

    @FXML
    public void handleModificar() {
        String id = txtIdModificar.getText();

        if (id == null || id.isEmpty()) {
            txtResultadoModificar.setText("SISTEMA: Primero debe buscar un registro con su ID.");
            return;
        }

        try {
            String nuevoNombre = txtNuevoNombre.getText();
            double nuevoPeso = Double.parseDouble(txtNuevoPeso.getText());
            int nuevaEdad = Integer.parseInt(txtNuevaEdad.getText());

            Persona pExistente = gestor.leer(id);

            if (pExistente != null) {
                pExistente.setNombre(nuevoNombre);
                // pExistente.setPeso(nuevoPeso); // Descomenta si usas este atributo
                // pExistente.setEdad(nuevaEdad); // Descomenta si usas este atributo
                
                txtResultadoModificar.setText("ÉXITO: Astronauta modificado correctamente:\n" + pExistente.toString());
            } else {
                txtResultadoModificar.setText("ERROR: No se encontró el elemento para actualizar.");
            }

        } catch (NumberFormatException e) {
            txtResultadoModificar.setText("ERROR: Por favor ingrese valores numéricos válidos en Peso y Edad.");
        }
    }

    @FXML
    private void handleCerrar() {
        Stage stage = (Stage) txtIdModificar.getScene().getWindow();
        stage.close();
    }
}