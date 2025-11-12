package org.example.playlist.Controller;

import org.example.playlist.Model.PlayList;
import org.example.playlist.Model.Song;
import org.example.playlist.Model.User;

import java.util.ArrayList;

public class PlayListController {
    private static PlayListController playListController;

    public static PlayListController getPlayListController(){
        if (playListController==null){
            playListController=new PlayListController();
        }
        return playListController;
    }
    public User user =new User();


    public void createPlayList(String name){

        PlayList playList=new PlayList(name);
        user.getPlayLists().add(playList);
    }

    public void addSongToPlayList(PlayList playList, Song song){
        playList.addLast(song);
    }

    public ArrayList<PlayList> allPlayList(){
        return user.getPlayLists();
    }


    public PlayList mergePlayList(PlayList playList1,PlayList playList2){
        for (Song song : playList2.getSongs()) {
            playList1.addLast(song);
        }
        playList1.setName(playList2.getName());
        user.getPlayLists().remove(playList2);
        return playList1;
    }

    public void deletePlayList(PlayList playList,Song song){
        playList.deleteSongs(song);

    }






}
