package com.example.PersonalBlog;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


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

}
