package com.novakalki.finance.controller;

import com.novakalki.finance.misc.TransactionType;
import com.novakalki.finance.model.Transaction;
import com.novakalki.finance.service.TransactionService;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/api")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    // Fetch from the database all the transactions of the user with the given id
    @RequestMapping(path = "/transactions/{userId}", method = RequestMethod.GET)
    @ResponseBody
    public List<Transaction> getAllTransactions(@PathVariable Long userId) {
        return transactionService.fetchTransactions(userId);
    }


    @RequestMapping(path = "/transactions/{userId}", method = RequestMethod.POST)
    @ResponseBody
    public void addTransaction(@PathVariable Long userId, @RequestBody Map<String, Object> transaction) {
        Transaction t = new Transaction();
        t.setTransactionId(Long.valueOf(transaction.get("transactionId").toString()));
        t.setTransactionAmount(new BigDecimal(transaction.get("transactionAmount").toString()));
        t.setTransactionType(TransactionType.valueOf(transaction.get("transactionType").toString()));
        t.setTransactionZoneId(transaction.get("transactionZoneId").toString());
        t.setTransactionTimeStamp(Instant.parse(transaction.get("transactionTimeStamp").toString()));
        transactionService.addTransaction(userId, t);
    }

    @RequestMapping(path = "/transactions/{userId}/{transactionId}", method = RequestMethod.DELETE)
    @ResponseBody
    public void removeTransaction(@PathVariable Long userId, @PathVariable Long transactionId) {
        transactionService.deleteTransaction(userId, transactionId);
        return;
    }

    @RequestMapping(path = "/transactions/{userId}/{transactionId}", method = RequestMethod.PUT)
    @ResponseBody
    public void updateTransaction(@PathVariable Long userId, @PathVariable Long transactionId, @RequestBody Map<String, Object> newTransaction) {
        Transaction t = new Transaction();
        t.setTransactionId(Long.valueOf(newTransaction.get("transactionId").toString()));
        t.setTransactionType(TransactionType.valueOf(newTransaction.get("transactionType").toString()));
        t.setTransactionZoneId(newTransaction.get("transactionZoneId").toString());
        t.setTransactionAmount(new BigDecimal(newTransaction.get("transactionAmount").toString()));
        t.setTransactionTimeStamp(Instant.parse(newTransaction.get("transactionTimeStamp").toString()));
        transactionService.updateTransaction(userId, transactionId, t);
    }

}
