package com.example.demo.service;

import com.example.demo.dto.AccountRequest;
import com.example.demo.entity.Account;
import com.example.demo.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final AccountRepository accountRepository;

    public Account registerAccount(AccountRequest request) {
        if (accountRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email này đã được sử dụng");
        }
        if (accountRepository.existsByPhone(request.getPhone())) {
            throw new RuntimeException("Số điện thoại này đã được sử dụng");
        }
        if (accountRepository.existsByCitizenId(request.getCitizenId())) {
            throw new RuntimeException("Số CCCD này đã được đăng ký");
        }

        Account account = new Account(request);
        return accountRepository.save(account);
    }
}
