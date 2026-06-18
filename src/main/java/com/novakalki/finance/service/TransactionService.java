package com.novakalki.finance.service;

import com.novakalki.finance.model.Transaction;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TransactionService {


    public List<Transaction> fetchTransactions(Long userId) {
        return new ArrayList<>();
    }

    public void addTransaction(Long userId, Transaction t) {
        return;
    }

    public void deleteTransaction(Long userId, Long transactionId) {
        return;
    }

    public void updateTransaction(Long userId, Long transactionId, Transaction t) {
        return;
    }
}
