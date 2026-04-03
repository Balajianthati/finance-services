package com.finance.user_service.service;


import com.finance.user_service.entity.Transaction;
import com.finance.user_service.repository.TransactionRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class DashboardService {

    @Autowired
    TransactionRepository transactionRepository;

    public Map<String, Object> getSummary(Long userId) {

        double totalIncome = 0;
        double totalExpense = 0;

        List<Transaction> transactions = transactionRepository.findAll();
        log.info("Total Transactions{}",transactions);
        for (Transaction t : transactions) {
            if (t.getType().equalsIgnoreCase("INCOME")) {
                totalIncome += t.getAmount();
            } else {
                totalExpense += t.getAmount();
            }
        }

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("totalIncome", totalIncome);
        result.put("totalExpense", totalExpense);
        result.put("netBalance", totalIncome - totalExpense);

        return result;
    }
}