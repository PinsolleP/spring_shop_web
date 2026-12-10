package fr.fms.spring_mvc.services;

import fr.fms.spring_mvc.dao.OrderRepository;
import fr.fms.spring_mvc.dao.OrderItemRepository;
import fr.fms.spring_mvc.model.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    public OrderService(OrderRepository orderRepository,
                        OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
    }

    @Transactional
    public Order createOrder(User user, List<CartItem> cartItems) {

        if (cartItems == null || cartItems.isEmpty()) {
            throw new IllegalArgumentException("The cart is empty.");
        }

        BigDecimal total = BigDecimal.ZERO;

        for (CartItem item : cartItems) {
            BigDecimal price = BigDecimal.valueOf(item.getArticle().getPrice());
            total = total.add(price.multiply(BigDecimal.valueOf(item.getQuantity())));
        }

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setTotal(total);

        orderRepository.save(order);

        for (CartItem item : cartItems) {
            OrderItem orderItem = new OrderItem();

            orderItem.setOrder(order);
            orderItem.setArticle(item.getArticle());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setUnitPrice(
                    BigDecimal.valueOf(item.getArticle().getPrice())
            );

            orderItemRepository.save(orderItem);
        }

        return order;
    }
}
