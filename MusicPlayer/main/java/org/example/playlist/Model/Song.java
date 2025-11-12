package org.example.playlist.Model;

import java.util.Date;

public class Song {

    private String artistName;
    private String trackName;
    private String releaseDate;
    private String genre;
    private String len;
    private String topic;
    private String link;
    private boolean liked;

    public Song(String artist_name, String track_name, String release_date, String genre, String topic) {
        this.artistName = artist_name;
        this.trackName = track_name;
        this.releaseDate = release_date;
        this.genre = genre;
        this.topic = topic;

    }

    public boolean isLiked() {
        return liked;
    }

    public void setLiked(boolean liked) {
        this.liked = liked;
    }

    public String getArtistName() {
        return artistName;
    }

    public void setArtistName(String artist_name) {
        this.artistName = artist_name;
    }

    public String getTrackName() {
        return trackName;
    }

    public void setTrackName(String track_name) {
        this.trackName = track_name;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String release_date) {
        this.releaseDate = release_date;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getLen() {
        return len;
    }

    public void setLen(String len) {
        this.len = len;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getLink() {
        return link;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Song song = (Song) obj;
        return trackName.equals(song.trackName) && artistName.equals(song.artistName);
    }

    @Override
    public int hashCode() {
        return trackName.hashCode() + artistName.hashCode();
    }
}
