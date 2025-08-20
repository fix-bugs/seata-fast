package muc.seatafast.user.dal;

import muc.seatafast.user.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {

    @Modifying
    @Query("update user set balance = balance + :price, version = version + 1 where id = :userId and version = :version")
    int updateBalance(Long userId, Integer price, Integer version);
}
