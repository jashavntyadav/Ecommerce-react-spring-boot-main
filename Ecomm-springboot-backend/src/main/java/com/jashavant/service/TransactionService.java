package com.jashavant.service;

import com.jashavant.model.Order;
import com.jashavant.model.Seller;
import com.jashavant.model.Transaction;

import java.util.List;

public interface TransactionService {

    Transaction createTransaction(Order order);
    List<Transaction> getTransactionBySeller(Seller seller);
    List<Transaction>getAllTransactions();
}
