package com.banking.dto;

import lombok.Data;

@Data
public class TransferResponseDTO {

    private TransactionResponseDTO debitTransaction;

    private TransactionResponseDTO creditTransaction;
}
