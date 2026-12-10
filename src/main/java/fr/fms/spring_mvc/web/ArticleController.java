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
import fr.fms.spring_mvc.services.CartService;
import jakarta.servlet.http.HttpSession;
import fr.fms.spring_mvc.model.User;
import fr.fms.spring_mvc.model.Role;

import java.util.Map;

@Controller
public class ArticleController {

    private final ArticleService articleService;
    private final CategoryRepository categoryRepository;
    private final CartService cartService;

    public ArticleController(ArticleService articleService, CategoryRepository categoryRepository, CartService cartService){
        this.articleService = articleService;
        this.categoryRepository = categoryRepository;
        this.cartService = cartService;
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
                                RedirectAttributes redirectAttributes,
                                HttpSession session){

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        articleService.deleteArticle(id);

        redirectAttributes.addAttribute("page", page);
        redirectAttributes.addAttribute("keyword", keyword);

        return "redirect:/home";
    }

    @GetMapping("/article")
    public String article(Model model, HttpSession session){

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        model.addAttribute("article", new Article());
        model.addAttribute("categories", categoryRepository.findAll());

        return "article";
    }

    @PostMapping("/save")
    public String saveArticle(@ModelAttribute("article") @Valid Article article, BindingResult bindingResult, Model model, HttpSession session){

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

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
    public String editArticle(Model model, @RequestParam("id") Long id, HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        Article article = articleService.getArticle(id);
        model.addAttribute("article", article);
        model.addAttribute("categories", categoryRepository.findAll());

        return "article";
    }

    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("id") Long articleId,
                            HttpSession session) {

        cartService.addArticle(session, articleId);

        return "redirect:/home";
    }

    @GetMapping("/cart")
    public String cart(Model model, HttpSession session) {

        Map<Long, Integer> cart = cartService.getCart(session);

        model.addAttribute("cart", cart);
        model.addAttribute("articles", cartService.getCartArticles(session));
        model.addAttribute("total", cartService.getCartTotal(session));

        return "cart";
    }

    @PostMapping("/remove-from-cart")
    public String removeFromCart(@RequestParam("id") Long articleId,
                                 HttpSession session) {

        cartService.removeArticle(session, articleId);

        return "redirect:/cart";
    }

    @PostMapping("/clear-cart")
    public String clearCart(HttpSession session) {

        cartService.clearCart(session);

        return "redirect:/home";
    }

    private boolean isAdmin(HttpSession session) {
        User user = (User) session.getAttribute("user");
        return user != null && user.getRole() == Role.ADMIN;
    }
}
