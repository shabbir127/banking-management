package com.banking.entity;

import lombok.Data;

@Data
public class TransferResponse {

    private Transaction debitTransaction;

    private Transaction creditTransaction;
}
