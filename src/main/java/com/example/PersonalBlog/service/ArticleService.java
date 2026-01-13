package com.example.PersonalBlog.service;

import com.example.PersonalBlog.model.Article;
import com.example.PersonalBlog.repository.ArticleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArticleService {

    private final ArticleRepository repository;

    public ArticleService(ArticleRepository repository) {
        this.repository = repository;
    }


    public List<Article> findAll() {
        return repository.findAll();
    }

    public Optional<Article> findById(String id) {
        return repository.findById(id);
    }

    public void save(Article article) {

        int lastId = repository.getLastId() + 1;
        article.setId(String.valueOf(lastId));

        if (article.getPublishedAt() == null) {
            article.setPublishedAt();
        }
        repository.save(article);
    }

    public void deleteById(String id) {

        repository.deleteById(id);
    }

    public void updateArticle(String id, String title, String content) {

        repository.updateArticle(id, title, content);
    }
}
