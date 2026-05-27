package re.bt2.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import re.bt2.entity.Order;

public interface OrderRepository
        extends JpaRepository<Order, Long> {
}
