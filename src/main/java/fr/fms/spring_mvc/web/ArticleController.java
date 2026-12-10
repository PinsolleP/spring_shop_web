package fr.fms.spring_mvc.web;

import fr.fms.spring_mvc.model.Article;
import fr.fms.spring_mvc.services.ArticleService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import fr.fms.spring_mvc.dao.CategoryRepository;

import java.util.List;

@Controller
public class ArticleController {

    private final ArticleService articleService;
    private final CategoryRepository categoryRepository;

    public ArticleController(ArticleService articleService, CategoryRepository categoryRepository){
        this.articleService = articleService;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping("/home")
    public String home(Model model, @RequestParam(name ="page", defaultValue = "0")int page,
                       @RequestParam(name="keyword", defaultValue = "")String keyword){

        Page<Article> articles = articleService.searchArticles(keyword, page, 5);

        model.addAttribute("listArticle", articles);
        model.addAttribute("keyword", keyword);
        model.addAttribute("categories", categoryRepository.findAll());

        return "articles";
    }

    @PostMapping("/delete")
    public String deleteArticle(@RequestParam("id") Long id,
                                @RequestParam(name="page", defaultValue = "0")int page,
                                @RequestParam(name="keyword",defaultValue = "")String keyword,
                                RedirectAttributes redirectAttributes){

        articleService.deleteArticle(id);

        redirectAttributes.addAttribute("page", page);
        redirectAttributes.addAttribute("keyword", keyword);

        return "redirect:/home";
    }

    @GetMapping("/article")
    public String article(Model model){
        model.addAttribute("article", new Article());
        model.addAttribute("categories", categoryRepository.findAll());
        return "article";
    }

    @PostMapping("/save")
    public String saveArticle(@ModelAttribute("article") @Valid Article article, BindingResult bindingResult, Model model){
        if(bindingResult.hasErrors()){
            model.addAttribute("categories", categoryRepository.findAll());
            return "article";
        }
        articleService.saveArticle(article);
        return "redirect:/home";
    }

    @GetMapping("/category")
    public String articlesByCategory(Model model,
                                     @RequestParam("id") long categoryId,
                                     @RequestParam(name = "page", defaultValue = "0") int page) {

        Page<Article> articles = articleService.getArticlesByCategory(categoryId, page, 5);

        model.addAttribute("listArticle", articles);
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("selectedCategory", categoryId);

        return "articles";
    }

    @GetMapping("/edit")
    public String editArticle(Model model, @RequestParam("id") Long id) {
        Article article = articleService.getArticle(id);
        model.addAttribute("article", article);
        model.addAttribute("categories", categoryRepository.findAll());
        return "article";
    }
}
