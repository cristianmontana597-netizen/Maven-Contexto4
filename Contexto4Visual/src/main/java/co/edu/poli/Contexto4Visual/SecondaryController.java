package co.edu.poli.Contexto4Visual;

import java.io.IOException;
import javafx.fxml.FXML;

public class SecondaryController {
    @FXML
    private void switchToPrimary() throws IOException {
        App.setRoot("Principal");
    }
}