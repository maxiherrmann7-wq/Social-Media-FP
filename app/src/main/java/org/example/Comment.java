package org.example;

public class Comment {
    String text;
    String username;
    int like;
    boolean editiert;

    Comment(String text, String username) {
        this.text = text;
        this.username = username;
        this.like = 0;
        this.editiert = false;
    }

    public void like(User user) {
        this.like++;
    }

    public void unlike(User user) {
        this.like--;
    }

    public void edit(String text) {
        this.text = text;
        this.editiert = true;
    }
}
