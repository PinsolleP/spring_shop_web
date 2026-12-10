package fr.fms.spring_mvc.dao;

import fr.fms.spring_mvc.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
