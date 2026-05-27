package re.bt2.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import re.bt2.dto.AccountRequest;
import re.bt2.entity.UserAccount;
import re.bt2.service.impl.AccountService;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public UserAccount create(
            @Valid @RequestBody AccountRequest request
    ) {

        return accountService.create(request);
    }
}