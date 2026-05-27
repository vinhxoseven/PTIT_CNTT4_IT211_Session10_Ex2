package re.bt2.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import re.bt2.dto.OrderRequest;
import re.bt2.entity.Order;
import re.bt2.entity.User;
import re.bt2.repository.OrderRepository;
import re.bt2.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    private final UserRepository userRepository;

    @Override
    public Order create(OrderRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow();

        Order order = Order.builder()
                .user(user)
                .totalAmount(request.getTotalAmount())
                .status("PENDING")
                .build();

        return orderRepository.save(order);
    }
}