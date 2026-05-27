package re.bt2.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import re.bt2.entity.UserAccount;

import java.util.Optional;

public interface UserAccountRepository
        extends JpaRepository<UserAccount, Long> {

    Optional<UserAccount> findByUserId(Long userId);
}