package com.example.demo.entity;

import com.example.demo.dto.AccountRequest;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private String citizenId;

    public Account(AccountRequest request) {
        this.fullName = request.getFullName();
        this.email = request.getEmail();
        this.phone = request.getPhone();
        this.citizenId = request.getCitizenId();
    }
}
