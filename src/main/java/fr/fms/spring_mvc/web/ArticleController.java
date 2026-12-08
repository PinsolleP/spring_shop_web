package fr.fms.spring_mvc.web;

import fr.fms.spring_mvc.model.Article;
import fr.fms.spring_mvc.services.ArticleService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService){
        this.articleService = articleService;
    }

    @GetMapping("/home")
    public String home(Model model, @RequestParam(name ="page", defaultValue = "0")int page){

        Page<Article> articles = articleService.getArticlesByPage(page, 5);

        model.addAttribute("listArticle", articles);

        return "articles";
    }
}
