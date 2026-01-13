package com.example.PersonalBlog;

import com.example.PersonalBlog.model.Article;
import com.example.PersonalBlog.repository.FileSystemArticleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


@SpringBootTest
@ActiveProfiles("test")
public class FileSystemArticleRepositoryTest {

    @Autowired
    FileSystemArticleRepository repository;

    @BeforeEach
    void cleanRepo() {
        repository.deleteAll(); // you add this method
    }

    @Test
    void saveAndFindArticle() {

        Article article = new Article("Test title", "Test content");
        article.setId("1");

        repository.save(article);

        Optional<Article> found = repository.findById(article.getId());
        assertTrue(found.isPresent());

        assertEquals("Test title", found.get().getTitle());
    }

    @Test
    void deleteArticle() {
        Article article = new Article("Delete me", "Content");
        article.setId("1");

        repository.save(article);
        repository.deleteById(article.getId());

        Optional<Article> found = repository.findById(article.getId());
        assertTrue(found.isEmpty());
    }

    @Test
    void findAll() {
        Article article = new Article("Test title", "Test content");
        Article article2 = new Article("Test title2", "Test content2");
        article.setId("1");
        article2.setId("2");

        repository.save(article);
        repository.save(article2);

        List<Article> articleList = repository.findAll();

        assertEquals(2, articleList.size());
    }

    @Test
    void updateArticle() {

        Article article = new Article("Test title", "Test content");
        article.setId("1");
        repository.save(article);

        repository.updateArticle(article.getId(), "New title", "New content");

        Optional<Article> found = repository.findById(article.getId());
        assertTrue(found.isPresent());

        assertEquals("New title", found.get().getTitle());
    }

}
