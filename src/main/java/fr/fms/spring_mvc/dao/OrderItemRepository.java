package fr.fms.spring_mvc.dao;

import fr.fms.spring_mvc.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
