package fr.fms.spring_mvc.services;

import fr.fms.spring_mvc.dao.ArticleRepository;
import fr.fms.spring_mvc.model.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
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

    public Page<Article> getArticlesByPage(int page, int size){
        return articleRepository.findAll(PageRequest.of(page, size, Sort.by("id")));
    }

    public Page<Article> searchArticles(String keyword, int page, int size){
        return articleRepository.findByNameContains(keyword, PageRequest.of(page, size));
    }

    public void deleteArticle(Long id) {
        articleRepository.deleteById(id);
    }

    public Article saveArticle(Article article) {
        return articleRepository.save(article);
    }

    public Page<Article> getArticlesByCategory(long categoryId, int page, int size) {
        return articleRepository.findByCategoryId(
                categoryId,
                PageRequest.of(page, size, Sort.by("id"))
        );
    }

    public Article getArticle(Long id) {
        return articleRepository.findById(id).orElse(null);
    }
}
