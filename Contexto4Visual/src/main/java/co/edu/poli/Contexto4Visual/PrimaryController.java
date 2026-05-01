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

    // Se instancia el gestor que contiene la lógica de negocio
    private ImplementacionOperacionCRUD gestor = new ImplementacionOperacionCRUD();

    // --- MÉTODOS DE PERSISTENCIA (ARCHIVOS) ---

 // --- MÉTODOS DE PERSISTENCIA (ARCHIVOS) ---

    @FXML
    private void onGuardar() {
        ImplementacionOperacionCRUD crud = new ImplementacionOperacionCRUD();
        
        try {
            // Se utiliza el método que ya tienes programado
            String mensaje = crud.serializar(gestor.leerTodo(), "", "tripulacion.bin");
            txtAreaSalida.setText(mensaje);
        } catch (Exception e) {
            txtAreaSalida.setText("ERROR al guardar el archivo: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void onCargar() {
        ImplementacionOperacionCRUD crud = new ImplementacionOperacionCRUD();
        
        try {
            // 1. Deserializamos el archivo
            co.edu.poli.contexto4.modelo.Persona[] recuperados = crud.deserializar("", "tripulacion.bin");
            
            if (recuperados != null) {
                // 2. Obtenemos la referencia de la lista actual en memoria
                co.edu.poli.contexto4.modelo.Persona[] listaMemoria = gestor.leerTodo();
                
                // 3. Limpiamos la memoria y copiamos los datos recuperados
                // Asumiendo que ambas listas tienen el mismo tamaño máximo
                for (int i = 0; i < listaMemoria.length; i++) {
                    listaMemoria[i] = null; // Limpiamos la posición
                }
                for (int i = 0; i < recuperados.length; i++) {
                    if (recuperados[i] != null) {
                        listaMemoria[i] = recuperados[i];
                    }
                }
                
                // 4. Formateamos la salida para el TextArea
                StringBuilder sb = new StringBuilder("--- LISTADO DE TRIPULACIÓN (Cargado) ---\n");
                for (co.edu.poli.contexto4.modelo.Persona p : recuperados) {
                    if (p != null) {
                        sb.append(p.toString()).append("\n");
                    }
                }
                
                txtAreaSalida.setText(sb.toString());
            } else {
                txtAreaSalida.setText("SISTEMA: El archivo está vacío o no contiene datos válidos.");
            }
        } catch (Exception e) {
            txtAreaSalida.setText("ERROR al cargar el archivo: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // --- MÉTODOS DE VISUALIZACIÓN ---

    @FXML
    private void onMostrar() {
        // Muestra una vista rápida (puedes limitarlo si tu gestor lo permite)
        mostrarEnPantalla("--- VISTA RÁPIDA DE REGISTROS ---");
    }

    @FXML
    private void onMostrarTodos() {
        Persona[] lista = gestor.leerTodo();
        
        if (lista == null || lista[0] == null) {
            txtAreaSalida.setText("SISTEMA: La lista está vacía en memoria.");
            return;
        }

        StringBuilder sb = new StringBuilder("--- LISTADO ACTUAL ---\n");
        for (Persona p : lista) {
            if (p != null) sb.append(p.toString()).append("\n----------------\n");
        }
        txtAreaSalida.setText(sb.toString());
    }
    private void mostrarEnPantalla(String titulo) {
        Persona[] lista = gestor.leerTodo();
        if (lista == null || lista.length == 0) {
            txtAreaSalida.setText(titulo + "\nNo hay datos registrados.");
            return;
        }

        StringBuilder sb = new StringBuilder(titulo + "\n");
        sb.append("========================================\n");
        for (Persona p : lista) {
            if (p != null) {
                sb.append(p.toString()).append("\n");
                sb.append("----------------------------------------\n");
            }
        }
        txtAreaSalida.setText(sb.toString());
    }

    // --- NAVEGACIÓN ENTRE VENTANAS ---

    @FXML
    private void onCrear() {
        cambiarEscena("Crear.fxml", "Registrar Nuevo Astronauta");
    }

    @FXML
    private void onModificar() {
        cambiarEscena("/co/edu/poli/Contexto4Visual/VentanaModificar.fxml", "Modificar Tripulación");
    }
    @FXML
    private void onEliminar() {
        cambiarEscena("ventanaEliminar.fxml", "Eliminar Registro");
    }

    @FXML
    private void onAbrirBuscar() {
       
        cambiarEscena("/co/edu/poli/Contexto4Visual/Buscar.fxml", "Buscador de Tripulación");
    }

    private void cambiarEscena(String fxml, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Parent root = loader.load();
            
            if (root == null) {
                throw new IOException("El archivo FXML no pudo ser cargado.");
            }

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle(titulo);
            
            // CRÍTICO: Al cerrar cualquier ventana secundaria, 
            // se ejecuta onMostrarTodos() para ver los cambios de inmediato.
            stage.setOnHiding(event -> onMostrarTodos());
            
            stage.show();
            
        } catch (Exception e) {
            txtAreaSalida.setText("ERROR: No se pudo cargar " + fxml);
            System.err.println("Error detallado al cargar FXML:");
            e.printStackTrace();
        }
    }
}