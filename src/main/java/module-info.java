module com.example.animationpratiquetp {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.animationpratiquetp to javafx.fxml;
    exports com.example.animationpratiquetp;
}