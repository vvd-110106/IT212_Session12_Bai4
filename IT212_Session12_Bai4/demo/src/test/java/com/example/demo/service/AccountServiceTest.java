package com.example.demo.service;

import com.example.demo.dto.AccountRequest;
import com.example.demo.entity.Account;
import com.example.demo.repository.AccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private AccountService accountService;

    private AccountRequest validRequest;

    @BeforeEach
    void setUp() {
        validRequest = new AccountRequest();
        validRequest.setFullName("Nguyễn Văn A");
        validRequest.setEmail("test@gmail.com");
        validRequest.setPhone("0901234567");
        validRequest.setCitizenId("001090123456");
    }

    @Test
    @DisplayName("Đăng ký thành công - Dữ liệu hợp lệ")
    void registerAccount_Success() {
        // Given
        when(accountRepository.existsByEmail(validRequest.getEmail())).thenReturn(false);
        when(accountRepository.existsByPhone(validRequest.getPhone())).thenReturn(false);
        when(accountRepository.existsByCitizenId(validRequest.getCitizenId())).thenReturn(false);
        
        Account savedAccount = new Account(validRequest);
        when(accountRepository.save(any(Account.class))).thenReturn(savedAccount);

        // When
        Account result = accountService.registerAccount(validRequest);

        // Then
        assertNotNull(result);
        assertEquals(validRequest.getEmail(), result.getEmail());
        verify(accountRepository, times(1)).save(any(Account.class));
    }

    @Test
    @DisplayName("Đăng ký thất bại - Trùng lặp Email")
    void registerAccount_Failed_DuplicateEmail() {
        // Given
        when(accountRepository.existsByEmail(validRequest.getEmail())).thenReturn(true);

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            accountService.registerAccount(validRequest);
        });

        assertEquals("Email này đã được sử dụng", exception.getMessage());
        verify(accountRepository, never()).save(any(Account.class));
    }
}
