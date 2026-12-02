package com.banking.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String accountNumber;

    private String accountType;
    private BigDecimal balance;
    private String status;

    @ManyToOne
    @JoinColumn(name="customer_id",nullable=false)
    private Customer customer;

}
