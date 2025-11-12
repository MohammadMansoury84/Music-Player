package org.example.playlist.Model;

import java.util.ArrayList;

public class User {
    private ArrayList<PlayList> playLists;
    private PlayList likedList;

    public User() {
        this.playLists =new ArrayList<>();
        this.likedList=new PlayList("LikedList");
        playLists.add(likedList);
    }


    public PlayList getLikedList() {
        return likedList;
    }

    public void setLikedList(PlayList likedList) {
        this.likedList = likedList;
    }

    public ArrayList<PlayList> getPlayLists() {
        return playLists;
    }

    public void setPlayLists(ArrayList<PlayList> playLists) {
        this.playLists = playLists;
    }
}
