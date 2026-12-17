package br.com.zenon.repository;

import br.com.zenon.model.Transaction;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TransactionMapRepository implements TransactionRepository{
    private final Map<String, Transaction> transactionsByOringinName;

    public TransactionMapRepository(List<Transaction> transactions){
        Objects.requireNonNull(transactions);
        this.transactionsByOringinName =
        transactions.stream().collect(Collectors.toMap(t -> t.originCustomer().name(), Function.identity()));
    }

    @Override
    public Optional<Transaction> getTransactionByOriginCustomerName(String originCustomerName) {
        Objects.requireNonNull(originCustomerName);
        return Optional.ofNullable(transactionsByOringinName.get(originCustomerName));
    }
}
