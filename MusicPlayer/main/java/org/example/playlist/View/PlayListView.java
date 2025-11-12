package org.example.playlist.View;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import org.example.playlist.HelloApplication;

import java.net.URL;
import java.util.ResourceBundle;

public class PlayListView implements Initializable {

    @FXML
    private Button playListBut;

    @FXML
    private Button settingBut;



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        playListBut.setOnMouseClicked(mouseEvent -> {
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("playlistView.fxml"));
                Scene scene = new Scene(fxmlLoader.load());
                HelloApplication.mainStage.setScene(scene);
                HelloApplication.mainStage.show();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

    }
}
