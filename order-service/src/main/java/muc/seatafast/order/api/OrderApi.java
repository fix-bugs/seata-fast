package muc.seatafast.order.api;

import jakarta.annotation.Resource;
import muc.seatafast.common.api.OrderFacade;
import muc.seatafast.order.domain.Order;
import muc.seatafast.order.service.OrderService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderApi implements OrderFacade {

    @Resource
    public OrderService orderService;
    @Override
    public Long createOrder(Long userId, Long productId, Integer price) {
        Order order = orderService.createOrder(userId, productId, price);
        return order.getId();
    }
}
