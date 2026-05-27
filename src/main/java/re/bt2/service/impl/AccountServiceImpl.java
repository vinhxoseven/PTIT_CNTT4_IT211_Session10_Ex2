package re.bt2.service.impl;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import re.bt2.dto.AccountRequest;
import re.bt2.entity.User;
import re.bt2.entity.UserAccount;
import re.bt2.repository.UserAccountRepository;
import re.bt2.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final UserRepository userRepository;

    private final UserAccountRepository accountRepository;

    @Override
    public UserAccount create(AccountRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow();

        UserAccount account = UserAccount.builder()
                .user(user)
                .balance(request.getBalance())
                .build();

        return accountRepository.save(account);
    }
}
