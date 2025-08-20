package muc.seatafast.order.service;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import muc.seatafast.order.dal.OrderRepo;
import muc.seatafast.order.domain.Order;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Slf4j
public class OrderService {

    @Resource
    private OrderRepo orderRepo;

    public Order createOrder(Long userId, Long productId, Integer price)
    {
        Order order = new Order();
        order.setUserId(userId);
        order.setProductId(productId);
        order.setPrice(price);
        order.setOrderNo("order-" + System.currentTimeMillis());
        order.setCreateTime(LocalDateTime.now());
        log.info("创建订单：{}", order);
        return orderRepo.save(order);
    }
}
