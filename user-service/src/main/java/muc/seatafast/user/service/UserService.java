package muc.seatafast.user.service;

import jakarta.annotation.Resource;
import muc.seatafast.user.dal.UserRepo;
import muc.seatafast.user.domain.User;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Resource
    private UserRepo userRepo;

    public void updateBalance(Long userId, Integer price) {
        boolean success = false;
        while (!success) {
            User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("用户不存在"));
            int updateCount = userRepo.updateBalance(userId, price, user.getVersion());
            // 继续尝试更新
            if (updateCount == 0) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                continue;
            }
            success = true;
        }
    }
}
