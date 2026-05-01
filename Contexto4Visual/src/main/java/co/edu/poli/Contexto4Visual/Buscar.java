package co.edu.poli.Contexto4Visual;

import co.edu.poli.contexto4.modelo.Persona;
import co.edu.poli.contexto4.servicios.ImplementacionOperacionCRUD;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class Buscar {

    @FXML
    public TextField txtIdBuscar; // Debe coincidir con el fx:id

    @FXML
    public TextArea txtResultadoBusqueda; // Debe coincidir con el fx:id

    private ImplementacionOperacionCRUD gestor = new ImplementacionOperacionCRUD();

    @FXML
    public void handleBuscar() {
        // Prueba rápida:
        txtResultadoBusqueda.setText("El botón sí funciona. Buscando ID: " + txtIdBuscar.getText());
        
        String id = txtIdBuscar.getText();
        if (id == null || id.isEmpty()) return;

        Persona encontrado = gestor.leer(id);
        if (encontrado != null) {
            txtResultadoBusqueda.setText(encontrado.toString());
        } else {
            txtResultadoBusqueda.appendText("\nNo se encontró el ID: " + id);
        }
    }
}