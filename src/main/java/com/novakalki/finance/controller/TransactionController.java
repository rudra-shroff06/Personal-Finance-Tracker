package com.novakalki.finance.controller;

import com.novakalki.finance.misc.TransactionType;
import com.novakalki.finance.model.Transaction;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/api")
public class TransactionController {

    private List<Transaction> transactions = new ArrayList<>(Arrays.asList(new Transaction((long) 101, new BigDecimal(1000), TransactionType.EXPENSE, "2026-06-16T12:24:00.000Z", "India/Delhi"),
                                                        new Transaction((long) 102, new BigDecimal(10000), TransactionType.EXPENSE, "2026-06-16T12:24:00.000Z", "India/Delhi"),
                                                        new Transaction((long) 103, new BigDecimal(2000), TransactionType.INCOME, "2026-06-16T12:24:00.000Z", "India/Delhi")));

    // Fetch from the database all the transactions of the user with the given id
    @RequestMapping(path = "/transactions", method = RequestMethod.GET)
    @ResponseBody
    public List<Transaction> getAllTransactions() {
        // TODO: Database Connectivity
        return transactions;
    }


    @RequestMapping(path = "/transactions", method = RequestMethod.POST)
    @ResponseBody
    public void addTransaction(@RequestBody Map<String, Object> transaction) {
        // TODO: Database Connectivity
        Transaction t = new Transaction(Long.valueOf(transaction.get("transactionId").toString()), new BigDecimal(transaction.get("transactionAmount").toString()), TransactionType.valueOf(transaction.get("transactionType").toString()), transaction.get("transactionTimeStamp").toString(), transaction.get("transactionZoneId").toString());
        transactions.add(t);
    }

    @RequestMapping(path = "/transactions/{transactionId}", method = RequestMethod.DELETE)
    @ResponseBody
    public void removeTransaction(@PathVariable Long transactionId) {
        for(int i = 0; i < transactions.size(); i++) {
            if(transactions.get(i).getTransactionId().equals(transactionId)) {
                transactions.remove(i);
                break;
            }
        }
    }

}
