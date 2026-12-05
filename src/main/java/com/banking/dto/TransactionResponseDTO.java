package com.banking.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class TransactionResponseDTO {

    private Long id;

    private String transactionType;

    private BigDecimal amount;

    private String description;

    private LocalDateTime transactionDate;

    private String status;

    private Long accountId;

    private String accountNumber;
}
