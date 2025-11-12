package org.example.playlist.View;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.example.playlist.Controller.PlayListController;
import org.example.playlist.HelloApplication;
import org.example.playlist.Model.PlayList;
import org.example.playlist.Model.Song;


import java.io.File;
import java.net.URL;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;


public class PlayListSiting implements Initializable {

    @FXML
    private ImageView add;

    @FXML
    private Button addMusic;

    @FXML
    private TableColumn<Song, String> artistCol;

    @FXML
    private Button back;

    @FXML
    private Button chose;


    @FXML
    private Button create;

    @FXML
    private DatePicker date;

    @FXML
    private TableColumn<Song,  java.util.Date> dateCol;

    @FXML
    private TextField gener;

    @FXML
    private TableColumn<Song, String> genreCol;

    @FXML
    private TableColumn<Song, String> lenCol;

    @FXML
    private TableView<Song> musicTable;

    @FXML
    private TextField name;

    @FXML
    private TextField nameArtist;

    @FXML
    private TextField nameMusic;

    @FXML
    private ListView<String> playlistListView;

    @FXML
    private TextField topic;

    @FXML
    private TableColumn<Song, String> topicCol;

    @FXML
    private TableColumn<Song,Void> likedCol;

    @FXML
    private TableColumn<Song, String> trackCol;


    @FXML
    private Button nextBtn;

    @FXML
    private Button playPauseBtn;

    @FXML
    private Button prevBtn;

    @FXML
    private Slider progressSlider;

    PlayList targetPlayList;
    String targetUrl;
    String len;
    private MediaPlayer mediaPlayer;
    private int currentSongIndex = 0;
    private boolean isPlaying = false;
    List<Song> songs;
    Media media;




    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        loadPlayListTable();
        addPlayListToListView();

        artistCol.setCellValueFactory(new PropertyValueFactory<>("artistName"));
        trackCol.setCellValueFactory(new PropertyValueFactory<>("trackName"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("releaseDate"));
        genreCol.setCellValueFactory(new PropertyValueFactory<>("genre"));
        lenCol.setCellValueFactory(new PropertyValueFactory<>("len"));
        topicCol.setCellValueFactory(new PropertyValueFactory<>("topic"));

        likedCol.setCellFactory(col -> new TableCell<>() {
            private final Button likeButton = new Button("  ♡");

            {
                likeButton.setStyle("-fx-background-color: transparent; -fx-font-size: 18px; -fx-text-fill: #1DB954;");
                likeButton.setOnAction(e -> {
                    Song song = getTableView().getItems().get(getIndex());
                    if (song != null) {
                        if (!song.isLiked()) {
                            addToLikedPlaylist(song);
                            likeButton.setText("  ❤");
                        }
                        else {
                            deleteToLikedPlaylist(song);
                            likeButton.setText("  ♡");

                        }


                    }
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || getTableRow() == null || getTableRow().getItem() == null) {
                    setGraphic(null);
                } else {
                    Song song = (Song) getTableRow().getItem();
                    updateButton(song);
                    setGraphic(likeButton);
                }
            }

            private void updateButton(Song song) {
                if (song.isLiked()) {
                    likeButton.setText("  ❤");
                } else {
                    likeButton.setText("  ♡");
                }
            }


        });



        addContextMenuToTable();

        playlistListView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                for (PlayList playList : PlayListController.getPlayListController().allPlayList()) {
                    if (playList.getName().equals(newValue)) {
                        if (mediaPlayer != null) {
                            mediaPlayer.stop();
                            mediaPlayer.dispose();
                            mediaPlayer = null;
                        }
                        musicTable.refresh();
                        if (songs != null) {
                            songs.clear();
                        }
                        targetPlayList = playList;
                        isPlaying = false;
                        playPauseBtn.setText("▶");
                        currentSongIndex = 0;
                    }
                }
            }
            musicTable.getItems().clear();
            showPlayListSong();
        });

        create.setOnMouseClicked(mouseEvent -> {
            PlayListController.getPlayListController().createPlayList(name.getText());
            name.clear();
            addPlayListToListView();
        });

        add.setOnMouseClicked(mouseEvent -> {
            nameMusic.setVisible(true);
            nameArtist.setVisible(true);
            date.setVisible(true);
            gener.setVisible(true);
            addMusic.setVisible(true);
            topic.setVisible(true);
            chose.setVisible(true);

        });

        chose.setOnMouseClicked(mouseEvent -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("انتخاب فایل موزیک");
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Audio Files", "*.mp3", "*.wav", "*.aac")
            );
            File file = fileChooser.showOpenDialog(new Stage());

            if (file != null) {
                targetUrl= file.toURI().toString();
            }

            Media media=new Media(targetUrl);
             mediaPlayer= new MediaPlayer(media);

            mediaPlayer.setOnReady(() -> {
                Duration duration = media.getDuration();
                double seconds = duration.toSeconds();
                int minutes = (int) seconds / 60;
                int secs = (int) seconds % 60;
                len= String.format("%02d:%02d", minutes, secs);
            });
        });

        addMusic.setOnMouseClicked(mouseEvent -> {
            if (targetPlayList!=null) {

                Song song= new Song(nameArtist.getText(), nameMusic.getText(), date.getValue().toString(), gener.getText(), topic.getText());
                song.setLink(targetUrl);
                song.setLen(len);
                PlayListController.getPlayListController().addSongToPlayList(targetPlayList,song);
                nameMusic.setVisible(false);
                chose.setVisible(false);
                nameArtist.setVisible(false);
                date.setVisible(false);
                gener.setVisible(false);
                addMusic.setVisible(false);
                topic.setVisible(false);
                nameMusic.clear();
                nameArtist.clear();
                gener.clear();
                topic.clear();
            }
            else {
                Alert alert=new Alert(Alert.AlertType.ERROR);
                alert.setContentText("no playlist selected");
                alert.showAndWait();
            }
            showPlayListSong();
        });

        playPauseBtn.setOnMouseClicked(e -> {
            if (targetPlayList == null || targetPlayList.getSongs().isEmpty()) {
                return;
            }

            if (mediaPlayer == null) {
                loadAndPlaySong(currentSongIndex, targetPlayList);
                isPlaying = true;
                playPauseBtn.setText("⏸");
                return;
            }

            if (isPlaying) {
                mediaPlayer.pause();
                isPlaying = false;
                playPauseBtn.setText("▶");
            } else {
                mediaPlayer.play();
                isPlaying = true;
                playPauseBtn.setText("⏸");
            }
        });


        nextBtn.setOnMouseClicked(e -> playNextSong());


        prevBtn.setOnMouseClicked(e -> playPreviousSong());

        back.setOnMouseClicked(mouseEvent -> {
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("mainPage.fxml"));
                Scene scene = new Scene(fxmlLoader.load(),1546,850);
                HelloApplication.mainStage.setScene(scene);
                HelloApplication.mainStage.show();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        playlistListView.setOnMouseClicked(event -> {

            String selectedName = playlistListView.getSelectionModel().getSelectedItem();
            if (event.getButton() == MouseButton.SECONDARY && !selectedName.equals("LikedList")) {
                if (selectedName == null) return;
                PlayListController controller = PlayListController.getPlayListController();
                PlayList selectedPlayList = null;

                for (PlayList p : controller.allPlayList()) {
                    if (p.getName().equals(selectedName)) {
                        selectedPlayList = p;
                        break;
                    }
                }

                if (selectedPlayList != null) {
                    showMergeMenu(selectedPlayList, event.getScreenX(), event.getScreenY());
                }
            }
        });





    }

    private void addToLikedPlaylist(Song song) {
        song.setLiked(true);
        PlayListController.getPlayListController().addSongToPlayList(PlayListController.getPlayListController().user.getLikedList(),song );
    }
    private void deleteToLikedPlaylist(Song song) {
        song.setLiked(false);
        PlayListController.getPlayListController().deletePlayList(PlayListController.getPlayListController().user.getLikedList(),song);
        musicTable.refresh();
    }

    public void addPlayListToListView(){

            playlistListView.getItems().clear();
            for (PlayList playList : PlayListController.getPlayListController().allPlayList()) {
                playlistListView.getItems().add(playList.getName());
            }

            playlistListView.setCellFactory(list -> new ListCell<String>() {
                @Override
                protected void updateItem(String item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                    } else {
                        setText(item);
                        setFont(Font.font("Segoe UI Semibold", 16));
                        setTextFill(Color.web("#EAEAEA"));
                    }
                }
            });

    }

    public void loadPlayListTable(){
        playlistListView.getItems().addAll(PlayListController.getPlayListController().user.getLikedList().getName());
    }

    public void showPlayListSong(){

        if (targetPlayList != null) {
            musicTable.getItems().clear();
            musicTable.getItems().addAll(targetPlayList.getSongs());
        }
    }


    private void loadAndPlaySong(int index,PlayList playList) {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.dispose();
        }
        if (targetPlayList == null || targetPlayList.getSongs().isEmpty()) return;

        songs = playList.getSongs();
        if (index < 0 || index >= songs.size()) return;




        Song song = songs.get(index);
        media = new Media(song.getLink());
        mediaPlayer = new MediaPlayer(media);

        mediaPlayer.setOnReady(() -> {
            progressSlider.setMax(media.getDuration().toSeconds());
            mediaPlayer.play();
            isPlaying = true;
            playPauseBtn.setText("⏸");
        });


        mediaPlayer.currentTimeProperty().addListener((obs, oldTime, newTime) -> {
            progressSlider.setValue(newTime.toSeconds());
        });

        mediaPlayer.setOnEndOfMedia(this::playNextSong);

        progressSlider.setOnMousePressed(e -> mediaPlayer.pause());
        progressSlider.setOnMouseReleased(e -> {
            mediaPlayer.seek(Duration.seconds(progressSlider.getValue()));
            mediaPlayer.play();
        });
    }

    private void playNextSong() {
        if (targetPlayList == null || targetPlayList.getSongs().isEmpty()) return;
        currentSongIndex = (currentSongIndex + 1) % targetPlayList.getSongs().size();
        loadAndPlaySong(currentSongIndex, targetPlayList);

    }

    private void playPreviousSong() {
        if (targetPlayList == null || targetPlayList.getSongs().isEmpty()) return;
        currentSongIndex = (currentSongIndex - 1 + targetPlayList.getSongs().size()) % targetPlayList.getSongs().size();
        loadAndPlaySong(currentSongIndex,targetPlayList);
    }


    private void addContextMenuToTable() {
        ContextMenu contextMenu = new ContextMenu();
        MenuItem deleteItem = new MenuItem("Delete");

        deleteItem.setOnAction(e -> {
            Song selectedSong = musicTable.getSelectionModel().getSelectedItem();
            if (selectedSong != null && targetPlayList != null) {

                PlayListController.getPlayListController().deletePlayList(targetPlayList, selectedSong);


                musicTable.getItems().remove(selectedSong);
            }
        });

        contextMenu.getItems().add(deleteItem);

        musicTable.setRowFactory(tv -> {
            TableRow<Song> row = new TableRow<>();
            row.setOnContextMenuRequested(event -> {
                if (!row.isEmpty()) {
                    musicTable.getSelectionModel().select(row.getIndex());
                    contextMenu.show(row, event.getScreenX(), event.getScreenY());
                }
            });

            row.setOnMouseClicked(event -> {
                if (!event.isSecondaryButtonDown()) {
                    contextMenu.hide();
                }
            });
            return row;
        });
    }

    private void showMergeMenu(PlayList selectedPlayList, double x, double y) {
        ContextMenu contextMenu = new ContextMenu();
        Menu mergeMenu = new Menu("Merge with...");

        PlayListController controller = PlayListController.getPlayListController();

        for (PlayList other : controller.allPlayList()) {
            if (!other.equals(selectedPlayList) && !other.getName().equals("LikedList")) {
                MenuItem item = new MenuItem(other.getName());
                item.setOnAction(e -> {
                    PlayListController.getPlayListController().mergePlayList(selectedPlayList,other);
                    updatePlayList();
                });
                mergeMenu.getItems().add(item);
            }
        }

        contextMenu.getItems().add(mergeMenu);
        contextMenu.show(playlistListView, x, y);
    }

    private void updatePlayList() {
        if (playlistListView != null) {
            playlistListView.getItems().clear();
        }

        for (PlayList playList : PlayListController.getPlayListController().allPlayList()) {
            playlistListView.getItems().add(playList.getName());

        }
    }








}
