package com.example.PersonalBlog.repository;

import com.example.PersonalBlog.model.Article;

import java.util.List;
import java.util.Optional;

public interface ArticleRepository {

    List<Article> findAll();

    Optional<Article> findById(String id);

    void save(Article article);

    void deleteById(String id);

    int getLastId();

    void updateArticle(String id, String title, String content);
}
