module com.iucosoft.practika {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.iucosoft.practika to javafx.fxml;
    exports com.iucosoft.practika;
}