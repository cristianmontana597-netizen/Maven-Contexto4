package co.edu.poli.Contexto4Visual;

import java.io.IOException;
import co.edu.poli.contexto4.modelo.Persona;
import co.edu.poli.contexto4.servicios.ImplementacionOperacionCRUD;
import co.edu.poli.contexto4.servicios.OperacionArchivo;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

public class PrimaryController {

    @FXML
    private TextArea txtAreaSalida;

    private ImplementacionOperacionCRUD gestor = new ImplementacionOperacionCRUD();

    @FXML
    private void onGuardar() {
        try {
            Persona[] lista = gestor.leerTodo();
            String mensaje = ((OperacionArchivo) gestor).serializar(lista, "", "tripulacion.bin");
            txtAreaSalida.setText("SISTEMA:\n" + mensaje);
        } catch (Exception e) {
            txtAreaSalida.setText("Error al guardar: " + e.getMessage());
        }
    }

    @FXML
    private void onCargar() {
        try {
            Persona[] datos = ((OperacionArchivo) gestor).deserializar("", "tripulacion.bin");
            if (datos != null) txtAreaSalida.setText("SISTEMA:\nDatos cargados con éxito.");
        } catch (Exception e) {
            txtAreaSalida.setText("Error al cargar: " + e.getMessage());
        }
    }

    @FXML
    private void onMostrar() {
        mostrarEnPantalla("--- VISTA RÁPIDA ---");
    }

    @FXML
    private void onMostrarTodos() {
        mostrarEnPantalla("--- LISTADO COMPLETO ---");
    }

    private void mostrarEnPantalla(String titulo) {
        Persona[] lista = gestor.leerTodo();
        StringBuilder sb = new StringBuilder(titulo + "\n");
        for (Persona p : lista) {
            if (p != null) sb.append(p.toString()).append("\n");
        }
        txtAreaSalida.setText(sb.toString());
    }

    // --- NAVEGACIÓN CORREGIDA ---

    @FXML
    private void onCrear() {
        // Asegúrate de que el archivo se llame "Crear.fxml" con C mayúscula
        cambiarEscena("Crear.fxml", "Registrar Nuevo Astronauta");
    }

    @FXML
    private void onModificar() {
        cambiarEscena("VentanaModificar.fxml", "Modificar Registro");
    }

    @FXML
    private void onEliminar() {
        // En tu carpeta el archivo empieza con 'v' minúscula
        cambiarEscena("ventanaEliminar.fxml", "Eliminar Registro");
    }

    @FXML
    private void onAbrirBuscar() {
        cambiarEscena("VentanaBuscar.fxml", "Buscar Astronauta");
    }

    private void cambiarEscena(String fxml, String titulo) {
        try {
            // Intenta cargar el archivo directamente desde el classpath de la clase
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Parent root = loader.load();
            
            if (root == null) {
                throw new IOException("El archivo FXML no pudo ser cargado.");
            }

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle(titulo);
            
            // Refrescar al cerrar
            stage.setOnHiding(event -> onMostrarTodos());
            stage.show();
            
        } catch (Exception e) {
            // Esto te dirá en la consola exactamente qué falló (si fue el archivo o el controlador)
            txtAreaSalida.setText("ERROR: No se pudo cargar " + fxml);
            System.err.println("Error detallado al cargar FXML:");
            e.printStackTrace();
        }
    }
}