package com.example.hackathon.model.entity;

public class GameDisk {
    private int id;
    private String title;
    private String genre;
    private int quantity;


    public GameDisk(int id, String title, String genre, int quantity, String coverImage) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.quantity = quantity;
    }
    public GameDisk () {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }



}
