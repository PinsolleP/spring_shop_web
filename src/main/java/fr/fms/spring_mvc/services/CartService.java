package fr.fms.spring_mvc.services;

import fr.fms.spring_mvc.model.Article;
import fr.fms.spring_mvc.model.CartItem;
import org.springframework.stereotype.Service;
import jakarta.servlet.http.HttpSession;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CartService {

    private final ArticleService articleService;

    public CartService(ArticleService articleService) {
        this.articleService = articleService;
    }

    public void addArticle(HttpSession session, Long articleId) {

        Map<Long, Integer> cart =
                (Map<Long, Integer>) session.getAttribute("cart");

        if (cart == null) {
            cart = new HashMap<>();
        }
        cart.put(articleId, cart.getOrDefault(articleId, 0) + 1);

        session.setAttribute("cart", cart);

    }

    public Map<Long, Integer> getCart(HttpSession session) {

        Map<Long, Integer> cart =
                (Map<Long, Integer>) session.getAttribute("cart");

        if (cart == null) {
            return new HashMap<>();
        }

        return cart;
    }

    public void removeArticle(HttpSession session, Long articleId) {

        Map<Long, Integer> cart =
                (Map<Long, Integer>) session.getAttribute("cart");

        if (cart != null) {
            cart.remove(articleId);
            session.setAttribute("cart", cart);
        }

    }

    public void clearCart(HttpSession session) {
        session.removeAttribute("cart");
    }

    public List<CartItem> getCartArticles(HttpSession session) {

        Map<Long, Integer> cart = getCart(session);

        List<CartItem> articles = new ArrayList<>();

        for (Long articleId : cart.keySet()) {
            Article article = articleService.getArticle(articleId);
            Integer quantity = cart.get(articleId);

            if (article != null) {
                articles.add(new CartItem(article, quantity));
            }
        }

        return articles;
    }

    public BigDecimal getCartTotal(HttpSession session) {

        BigDecimal total = BigDecimal.ZERO;
        List<CartItem> items = getCartArticles(session);

        for (CartItem item : items) {

            BigDecimal price = BigDecimal.valueOf(item.getArticle().getPrice());
            Integer quantity = item.getQuantity();

            BigDecimal lineTotal = price.multiply(BigDecimal.valueOf(quantity));
            total = total.add(lineTotal);

        }
        return total;
    }
}