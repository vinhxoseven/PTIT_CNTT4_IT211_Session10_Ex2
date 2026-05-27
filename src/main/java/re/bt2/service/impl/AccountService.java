package re.bt2.service.impl;


import re.bt2.dto.AccountRequest;
import re.bt2.entity.UserAccount;

public interface AccountService {

    UserAccount create(AccountRequest request);
}
