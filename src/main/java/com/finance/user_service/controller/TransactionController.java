package com.finance.user_service.controller;

import com.finance.user_service.dto.TransactionDTO;
import com.finance.user_service.entity.Transaction;
import com.finance.user_service.repository.TransactionRepository;
import com.finance.user_service.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    @Autowired
    private TransactionService transactionService;

    @PostMapping("/create")
    public Transaction create(@Valid @RequestBody TransactionDTO dto) {

        Transaction t = new Transaction();
        t.setAmount(dto.getAmount());
        t.setType(dto.getType());
        t.setCategory(dto.getCategory());
        t.setDate(LocalDate.now());
        t.setNotes(dto.getNotes());
        t.setUserId(dto.getUserId());

        return transactionService.create(t);
    }

    @GetMapping("/")
    public List<Transaction> getAll() {
        return transactionService.getAll();
    }

    @GetMapping("/user/{userId}")
    public List<Transaction> getByUser(@PathVariable Long userId) {
        return transactionService.getByUser(userId);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        transactionService.delete(id);
        return "Deleted Successfully";
    }
}
