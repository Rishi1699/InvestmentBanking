package com.macquarie.bank.RishabhBank.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "bank_accounts")
@Data                   // Lombok: adds getters/setters, toString, equals, hashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder                // Allows builder pattern: BankAccount.builder().balance(500).build()
public class BankAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String accountNumber;

    @Column(nullable = false)
    private String accountHolderName;

    @Column(nullable = false)
    private String accountType; // e.g. Savings or Current

    @Column(nullable = false)
    private double balance;

    private LocalDateTime createdAt;

    @PrePersist
    public void setCreatedAt() {
        this.createdAt = LocalDateTime.now();
    }
    
    public double getBalance() {
        return this.balance;
    }

}
