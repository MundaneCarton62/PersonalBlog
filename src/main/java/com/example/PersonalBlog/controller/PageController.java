package com.example.PersonalBlog.controller;

import com.example.PersonalBlog.model.Article;
import com.example.PersonalBlog.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@SuppressWarnings("unused")
public class PageController {

    @Autowired
    ArticleService service;

    @GetMapping("/")
    @SuppressWarnings("unused")
    public String root() {
        return "redirect:/home";
    }

    @GetMapping("/home")
    @SuppressWarnings("unused")
    public String home(Model model) {
        model.addAttribute("articles", service.findAll());
        return "home"; // home.html
    }

    @GetMapping("/article/{id}")
    @SuppressWarnings("unused")
    public String showArticle(Model model, @PathVariable String id) {
        Article article = service.findById(id).
                orElseThrow(() -> new RuntimeException("Article not found"));

        model.addAttribute("article", article);
        return "article"; // article.html
    }




    /////////////////////////////////////////////////Admin Section/////////////////////////////////////////////////


    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    @SuppressWarnings("unused")
    public String showArticle(Model model) {
        model.addAttribute("articles", service.findAll());
        return "admin"; // home.html
    }

    @GetMapping("/admin/new")
    @PreAuthorize("hasRole('ADMIN')")
    @SuppressWarnings("unused")
    public String newArticleForm(){
        return "new";
    }
    @PostMapping("/admin/new")
    @PreAuthorize("hasRole('ADMIN')")
    @SuppressWarnings("unused")
    public String newArticle(@RequestParam String title,
                             @RequestParam String content){

        Article article = new Article(title,content);
        service.save(article);

        return "redirect:/admin";

    }


    @GetMapping("/admin/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @SuppressWarnings("unused")
    public String editArticle(@PathVariable String id, Model model) {
        Article article = service.findById(id).orElseThrow();
        model.addAttribute("article", article);
        return "edit";
    }

    @PostMapping("/admin/edit")
    @PreAuthorize("hasRole('ADMIN')")
    @SuppressWarnings("unused")
    public String editArticle(@RequestParam String id,
                              @RequestParam String title,
                             @RequestParam String content){

        Article article = new Article(title,content);
        service.updateArticle(id, title, content);

        return "redirect:/admin";

    }

    @GetMapping("/admin/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @SuppressWarnings("unused")
    public String deleteArticle (@PathVariable  String id){

        service.deleteById(id);
        return "redirect:/admin";
    }
}
