package com.example.PersonalBlog;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@SuppressWarnings("unused")
public class PageController {
    ArticleService service = new ArticleService();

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




    //Admin Section
    @GetMapping("/admin")
    @SuppressWarnings("unused")
    public String showArticle(Model model) {
        model.addAttribute("articles", service.findAll());
        return "admin"; // home.html
    }

    @GetMapping("/admin/new")
    @SuppressWarnings("unused")
    public String newArticleForm(){
        return "new";
    }
    @PostMapping("/new")
    @SuppressWarnings("unused")
    public String newArticle(@RequestParam String title,
                             @RequestParam String content){

        Article article = new Article(title,content);
        service.save(article);

        return "redirect:/admin";

    }


    @GetMapping("/admin/edit/{id}")
    @SuppressWarnings("unused")
    public String editArticle(@PathVariable String id, Model model) {
        Article article = service.findById(id).orElseThrow();
        model.addAttribute("article", article);
        return "edit";
    }

    @PostMapping("/edit")
    @SuppressWarnings("unused")
    public String editArticle(@RequestParam String id,
                              @RequestParam String title,
                             @RequestParam String content){

        Article article = new Article(title,content);
        service.updateArticle(id, title, content);

        return "redirect:/admin";

    }

    @GetMapping("/admin/delete/{id}")
    @SuppressWarnings("unused")
    public String deleteArticle (@PathVariable  String id){

        service.deleteById(id);
        return "redirect:/admin";
    }

}
