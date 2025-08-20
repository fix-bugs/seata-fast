package muc.seatafast.common.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "user-service", url = "http://localhost:8001", path = "/user")
public interface UserFacade {

    /**
     * 扣减用户余额
     *
     * @param userId 用户ID
     * @param amount 扣减金额
     */
    @RequestMapping("/deductBalance")
    void deductBalance(@RequestParam("userId") Long userId, @RequestParam("amount") Integer amount);
}
