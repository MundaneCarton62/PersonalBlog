package com.example.PersonalBlog.repository;

import com.example.PersonalBlog.model.Article;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@Repository
public class FileSystemArticleRepository implements ArticleRepository {

    private final ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .enable(SerializationFeature.INDENT_OUTPUT);

    private final File directory;

    private static final Logger log =
            LoggerFactory.getLogger(FileSystemArticleRepository.class);


    public FileSystemArticleRepository(
            @Value("${blog.storage.path}") String path){

        this.directory = new File(path);
    }


    @Override
    public List<Article> findAll() {

        if (!directory.exists()) {
            throw new RuntimeException("Could not find data/articles directory");
        }

        File[] files = directory.listFiles(
                file -> file.isFile() && file.getName().endsWith(".json"));

        List<Article> articles = new ArrayList<>();

        if (files != null) {
            for (File file : files) {
                try {
                    articles.add(objectMapper.readValue(file, Article.class));
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        return articles.stream()
                .sorted(Comparator.comparing(Article::getPublishedAt).reversed())
                .collect(Collectors.toList());
    }


    @Override
    public Optional<Article> findById(String id) {

        File file = new File(directory, id + ".json");
        if (!file.exists()) {
            return Optional.empty();
        }

        Article foundArticle = null;
        try {
            foundArticle = objectMapper.readValue(file, Article.class);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return Optional.ofNullable(foundArticle);
    }

    @Override
    public void save(Article article) {

        if (!directory.exists() && !directory.mkdirs()) {
            throw new RuntimeException("Could not create data/articles directory");
        }

        String filename = article.getId() + ".json";
        File file = new File(directory, filename);

        try {
            objectMapper.writeValue(file, article);
        } catch (IOException e) {
            throw new RuntimeException("Failed to save article", e);
        }
    }

    @Override
    public void deleteById(String id) {
        File fileToDelete = new File(directory, id + ".json");

        if (!fileToDelete.exists()) {
            throw new RuntimeException("Article not found");
        }

        if (!fileToDelete.delete()) {
            throw new RuntimeException("Could not delete article");
        }
    }

    public int getLastId() {

        if (!directory.exists()) {
            return 0;
        }

        File[] files = directory.listFiles(
                file -> file.isFile() && file.getName().matches("\\d+\\.json"));

        if (files == null || files.length == 0) {
            return 0;
        }

        return Arrays.stream(files)
                .map(file -> file.getName().replace(".json", ""))
                .mapToInt(Integer::parseInt)
                .max()
                .orElse(0);
    }

    public void updateArticle(String id, String newTitle, String newContent) {

        File file = new File(directory, id + ".json");
        if (!file.exists()) {
            return;
        }


        try {
            Article foundArticle = objectMapper.readValue(file, Article.class);
            foundArticle.setTitle(newTitle);
            foundArticle.setContent(newContent);

            objectMapper.writeValue(file, foundArticle);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void deleteAll() {
        File[] files = directory.listFiles(f -> f.isFile() && f.getName().endsWith(".json"));
        if (files != null) {
            for (File file : files) {
                if (!file.delete()) {
                    log.warn("Failed to delete article file: {}", file.getAbsolutePath());
                }
            }
        }
    }

}
