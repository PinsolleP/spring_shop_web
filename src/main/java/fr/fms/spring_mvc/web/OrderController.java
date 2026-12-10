package fr.fms.spring_mvc.web;

import fr.fms.spring_mvc.model.User;
import fr.fms.spring_mvc.services.CartService;
import fr.fms.spring_mvc.services.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class OrderController {

    private final OrderService orderService;
    private final CartService cartService;

    public OrderController(OrderService orderService,
                           CartService cartService) {
        this.orderService = orderService;
        this.cartService = cartService;
    }

    @PostMapping("/checkout")
    public String checkout(HttpSession session,
                           RedirectAttributes redirectAttributes) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        if (cartService.getCartArticles(session).isEmpty()) {
            redirectAttributes.addFlashAttribute(
                    "error", "Votre panier est vide."
            );
            return "redirect:/cart";
        }

        orderService.createOrder(
                user,
                cartService.getCartArticles(session)
        );

        cartService.clearCart(session);

        redirectAttributes.addFlashAttribute(
                "success", "Votre commande a été enregistrée."
        );

        return "redirect:/home";
    }
}
