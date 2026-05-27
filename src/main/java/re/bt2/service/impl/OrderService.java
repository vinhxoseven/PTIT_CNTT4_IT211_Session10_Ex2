package re.bt2.service.impl;


import re.bt2.dto.OrderRequest;
import re.bt2.entity.Order;

public interface OrderService {

    Order create(OrderRequest request);
}
