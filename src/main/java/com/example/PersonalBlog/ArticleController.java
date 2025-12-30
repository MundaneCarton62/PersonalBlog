package com.example.PersonalBlog;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@SuppressWarnings("unused")
public class ArticleController {
    ArticleService service = new ArticleService();

    @PostMapping("/articles")
    public String saveArticle(@RequestBody Article article){
        service.save(article);
        return "Article Saved";
    }

    @GetMapping("/articles")
    public List<Article> listArticles(){
        return service.findAll();
    }

    @GetMapping("/articles/{id}")
    public Optional<Article> findArticle(@PathVariable String id){
        return service.findById(id);
    }

    @DeleteMapping("/articles/{id}")
    public void deleteArticle(@PathVariable String id){
        service.deleteById(id);
    }
}
