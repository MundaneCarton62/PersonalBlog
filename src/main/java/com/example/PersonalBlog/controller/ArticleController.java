package com.example.PersonalBlog.controller;

import com.example.PersonalBlog.model.Article;
import com.example.PersonalBlog.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@SuppressWarnings("unused")
public class ArticleController {

    @Autowired
    ArticleService service;

    @PostMapping("/api/articles")
    public String saveArticle(@RequestBody Article article){
        service.save(article);
        return "Article Saved";
    }

    @GetMapping("/api/articles")
    public List<Article> listArticles(){
        return service.findAll();
    }

    @GetMapping("/api/articles/{id}")
    public Optional<Article> findArticle(@PathVariable String id){
        return service.findById(id);
    }

    @DeleteMapping("/api/articles/{id}")
    public void deleteArticle(@PathVariable String id){
        service.deleteById(id);
    }
}
