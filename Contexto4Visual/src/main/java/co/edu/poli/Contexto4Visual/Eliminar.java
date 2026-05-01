package co.edu.poli.Contexto4Visual;

import co.edu.poli.contexto4.modelo.Persona;
import co.edu.poli.contexto4.servicios.ImplementacionOperacionCRUD;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class Eliminar {

    @FXML public TextField txtCodigoEliminar;
    @FXML public TextArea txtResultadoEliminar;

    private ImplementacionOperacionCRUD gestor = new ImplementacionOperacionCRUD();

    @FXML
    public void handleEliminar() {
        String id = txtCodigoEliminar.getText();

        if (id == null || id.isEmpty()) {
            txtResultadoEliminar.setText("SISTEMA: Por favor ingrese el código/ID a eliminar.");
            return;
        }

        Persona eliminado = gestor.eliminar(id);

        if (eliminado != null) {
            txtResultadoEliminar.setText("ÉXITO: Se ha eliminado al siguiente registro:\n" + eliminado.toString());
        } else {
            txtResultadoEliminar.setText("ERROR: No se encontró ningún registro con el código/ID: " + id);
        }
    }

    @FXML
    private void handleCerrar() {
        Stage stage = (Stage) txtCodigoEliminar.getScene().getWindow();
        stage.close();
    }
}