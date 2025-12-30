package com.example.PersonalBlog;

import java.time.LocalDate;

public class Article {

    String id;
    String title;
    String content;
    LocalDate publishedAt;

    FileSystemArticleRepository repository = new FileSystemArticleRepository();

    @SuppressWarnings("unused")
    public Article(){
    }

    @SuppressWarnings("unused")
    public Article(String title, String content) {
        this.id = String.valueOf(repository.getLastId() + 1);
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
    public LocalDate getPublishedAt() {
        return publishedAt;
    }

    public void setPublishedAt() {
        this.publishedAt = LocalDate.now();
    }


}
