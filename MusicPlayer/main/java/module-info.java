module org.example.playlist {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.media;



    opens org.example.playlist to javafx.fxml;
    opens org.example.playlist.View to javafx.fxml;


    opens org.example.playlist.Model to javafx.base;


    exports org.example.playlist;
    exports org.example.playlist.View;
}
