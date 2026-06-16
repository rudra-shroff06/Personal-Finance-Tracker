package com.novakalki.finance.controller;

import com.novakalki.finance.misc.TransactionType;
import com.novakalki.finance.model.Transaction;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/api")
public class TransactionController {

    private List<Transaction> transactions = new ArrayList<>(Arrays.asList(new Transaction((long) 101, new BigDecimal(1000), TransactionType.EXPENSE),
                                                        new Transaction((long) 102, new BigDecimal(10000), TransactionType.EXPENSE),
                                                        new Transaction((long) 103, new BigDecimal(2000), TransactionType.INCOME)));

    // Fetch from the database all the transactions of the user with the given id
    @RequestMapping(path = "/transactions", method = RequestMethod.GET)
    @ResponseBody
    public List<Transaction> getAllTransactions() {
        return transactions;
    }


    @RequestMapping(path = "/transactions", method = RequestMethod.POST)
    @ResponseBody
    public void addTransaction(@RequestBody Transaction transaction) {
        transactions.add(transaction);
    }

}
