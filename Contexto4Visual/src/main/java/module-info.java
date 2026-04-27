module co.edu.poli.Contexto4Visual {
    requires javafx.controls;
    requires javafx.fxml;

    opens co.edu.poli.Contexto4Visual to javafx.fxml;
    exports co.edu.poli.Contexto4Visual;
}
