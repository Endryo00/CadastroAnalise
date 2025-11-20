module com.example.cadastroanalise {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.cadastroanalise to javafx.fxml;
    exports com.example.cadastroanalise;
}