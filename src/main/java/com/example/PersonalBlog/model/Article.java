package com.example.PersonalBlog.model;

import java.time.LocalDate;

public class Article {

    String id;
    String title;
    String content;
    LocalDate publishedAt;


    @SuppressWarnings("unused")
    public Article(){
    }

    @SuppressWarnings("unused")
    public Article(String title, String content) {
        this.title = title;
        this.content = content;
        this.publishedAt = LocalDate.now();
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    @SuppressWarnings("unused")
    public String getTitle() {
        return title;
    }

    @SuppressWarnings("unused")
    public void setTitle(String title) {
        this.title = title;
    }

    @SuppressWarnings("unused")
    public String getContent() {
        return content;
    }

    @SuppressWarnings("unused")
    public void setContent(String content) {
        this.content = content;
    }

    public LocalDate getPublishedAt() {
        return publishedAt;
    }

    public void setPublishedAt() {
        this.publishedAt = LocalDate.now();
    }


}
