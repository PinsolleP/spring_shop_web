package fr.fms.spring_mvc.web;

import fr.fms.spring_mvc.model.Article;
import fr.fms.spring_mvc.services.ArticleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService){
        this.articleService = articleService;
    }

    @GetMapping("/home")
    public String home(Model model){

        List<Article> articles = articleService.getAllArticles();

        model.addAttribute("listArticle", articles);

        return "articles";
    }
}
