package org.example;

import java.time.Instant;
import java.util.ArrayList;

public class Post {
    public String text;
    public boolean editiert;
    public Instant date;
    public int like;
    public String picture;
    public User user;
    public ArrayList<Comment> comments;

    Post(String text, String picture, User user) {
        this.text = text;
        this.editiert = false;
        this.date = Instant.now();
        this.like = 0;
        this.picture = picture;
        this.user = user;
        this.comments = new ArrayList<>();
        Feed.posts.add(this);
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

    public void addComment(Comment comment) {
        this.comments.add(comment);
    }



}
