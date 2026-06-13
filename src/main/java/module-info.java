module org.example.oenlayoutdemo {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.oenlayoutdemo to javafx.fxml;
    exports org.example.oenlayoutdemo;
}