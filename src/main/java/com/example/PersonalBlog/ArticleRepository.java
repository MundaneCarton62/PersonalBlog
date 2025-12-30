package com.example.PersonalBlog;

import java.util.List;
import java.util.Optional;

public interface ArticleRepository {

    List<Article> findAll();

    Optional<Article> findById(String id);

    void save(Article article);

    void deleteById(String id);
}
