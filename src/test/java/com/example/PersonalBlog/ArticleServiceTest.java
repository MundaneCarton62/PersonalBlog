package com.example.PersonalBlog;


import com.example.PersonalBlog.model.Article;
import com.example.PersonalBlog.repository.ArticleRepository;
import com.example.PersonalBlog.service.ArticleService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ArticleServiceTest {

    @Mock
    ArticleRepository repository;   //fake repository

    @InjectMocks
    ArticleService service;         //real service, fake repo inside

    @Test
    void save_generatesId(){

        //fake repository pretends the last stored id is 5
        when(repository.getLastId()).thenReturn(5);

        // WHEN: we save a new article
        Article article = new Article("Title", "Content");
        service.save(article);

        // THEN: service must generate and assign an id
        assertNotNull(article.getId());

        verify(repository).save(article);
    }

    @Test
    void findAll_returnsArticles(){

        //fake repository returns one article
        Article article = new Article("Title", "Content");
        when(repository.findAll()).thenReturn(List.of(article));

        // WHEN: service finds all the articles
        List<Article> result = service.findAll();

        // THEN: service returns the same list
        assertEquals(1, result.size());

        verify(repository).findAll();
    }

    @Test
    void findById_returnsArticle(){

        //fake repository returns one article when searching for id 1
        when(repository.findById("1")).
                thenReturn(Optional.of(new Article("Title", "Content")));

        // WHEN: service finds the article
        Optional<Article> result = service.findById("1");

        // THEN: article is present and correct
        assertTrue(result.isPresent());
        assertEquals("Title", result.get().getTitle());

        verify(repository).findById("1");
    }

    @Test
    void save_callsRepositorySave(){

        //fake repository pretends the last stored id is 5
        when(repository.getLastId()).thenReturn(1);

        Article article = new Article("Title", "Content");
        // WHEN: we save a new article
        service.save(article);

        // THEN: service must call repository.save(...)
        verify(repository).save(article);
    }

    @Test
    void delete_callsRepository(){

        //WHEN
        service.deleteById("1");

        //THEN: service delegates deletion to repository
        verify(repository).deleteById("1");
    }

    @Test
    void update_callsRepository(){

        // WHEN
        service.updateArticle("5","Updated title", "Updated content");

        // THEN: service delegates update to repository
        verify(repository).
                updateArticle("5","Updated title", "Updated content");
    }
}
