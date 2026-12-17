package br.com.zenon.repository;

import br.com.zenon.model.Transaction;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class TransactionListRepository implements TransactionRepository{
    private final List<Transaction> transactions;

    public TransactionListRepository(List<Transaction> transactions){
        Objects.requireNonNull(transactions);
        this.transactions = transactions;
    }

    @Override
    public Optional<Transaction> getTransactionByOriginCustomerName(String originCustomerName) {
        Objects.requireNonNull(originCustomerName);
        return transactions.stream().filter(t-> t.originCustomer().name().equals(originCustomerName)).findAny();
    }
}
