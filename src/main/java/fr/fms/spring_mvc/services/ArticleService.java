package fr.fms.spring_mvc.services;

import fr.fms.spring_mvc.dao.ArticleRepository;
import fr.fms.spring_mvc.model.Article;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }
}
