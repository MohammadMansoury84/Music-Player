package org.example.playlist.Model;


import java.util.ArrayList;

public class PlayList {

    private String name;
    private Node head;
    private Node tail;
    private int size;


    public PlayList(String name) {

        this.name = name;
        this.head=null;
        this.size=0;
    }

    private class Node {
        Song deta;
        Node next;

        Node(Song deta, Node next) {
            this.deta = deta;
            this.next = next;
        }

        public void setNext(Node next) {
            this.next = next;
        }

        public Node getNext() {
            return next;
        }

        public Song getDeta() {
            return deta;
        }

        public void setDeta(Song deta) {
            this.deta = deta;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isEmpty(){
        return size==0;
    }

    public boolean addLast(Song song){
        Node newNode=new Node(song,null);
        if(isEmpty()){
            head=newNode;
        }
        else {
            tail.setNext(newNode);
        }
        tail =newNode;
        size++;
        return true;

    }

    public Node getHead() {
        return head;
    }

    public void setHead(Node head) {
        this.head = head;
    }

    public Node getTail() {
        return tail;
    }

    public void setTail(Node tail) {
        this.tail = tail;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public ArrayList<Song> getSongs() {
        ArrayList<Song> songs = new ArrayList<>();
        Node current = head;
        while (current != null) {
            songs.add(current.getDeta());
            current = current.getNext();
        }
        return songs;
    }

    public void deleteSongs(Song song){
        if (isEmpty()) return;

        Node current = head;
        Node prev = null;

        while (current != null) {
            if (current.getDeta().equals(song)) {
                if (prev == null) {
                    head = current.getNext();
                    if (head == null) {
                        tail = null;
                    }
                } else {
                    prev.setNext(current.getNext());
                    if (current == tail) {
                        tail = prev;
                    }
                }
                size--;
                break;
            }
            prev = current;
            current = current.getNext();
        }
    }







}
