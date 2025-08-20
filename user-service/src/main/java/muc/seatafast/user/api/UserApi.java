package muc.seatafast.user.api;

import muc.seatafast.common.api.UserFacade;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserApi implements UserFacade {

    @Override
    public void deductBalance(Long userId, Integer amount) {
        // 这里可以调用实际的用户服务逻辑来扣减用户余额
        // 例如，调用 UserService 的方法来处理扣减逻辑
        // userService.deductBalance(userId, amount);
        System.out.println("Deducting balance for userId: " + userId + ", amount: " + amount);
    }
}
