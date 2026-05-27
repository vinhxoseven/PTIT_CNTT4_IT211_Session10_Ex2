package re.bt2.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import re.bt2.dto.OrderRequest;
import re.bt2.entity.Order;
import re.bt2.service.impl.OrderService;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public Order create(
            @Valid @RequestBody OrderRequest request
    ) {

        return orderService.create(request);
    }
}
