package com.finance.user_service.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TransactionDTO {

    @NotNull
    private Double amount;

    @NotNull
    private String type;

    private String category;

    private LocalDate date;

    private String notes;

    @NotNull
    private Long userId;
}