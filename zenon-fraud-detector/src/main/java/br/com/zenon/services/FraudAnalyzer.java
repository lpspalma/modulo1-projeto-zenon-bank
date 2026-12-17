package br.com.zenon.services;

import br.com.zenon.model.Transaction;
import br.com.zenon.model.TransactionType;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class FraudAnalyzer {
    private final List<Transaction> transactions;

    public FraudAnalyzer(List<Transaction> transactions){
        Objects.requireNonNull(transactions);
        this.transactions = transactions;
    }
    public long isFraud(){
        return transactions.stream().filter(Transaction::isFraud).count();
    }

    public List<Transaction> findingHighestFrauds(int limit){
        return transactions.stream()
                .filter(Transaction::isFraud)
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .limit(limit)
                .toList();
    }

    public List<String> findingSuspectsClients(int limit) {
        return transactions.stream()
                .filter(Transaction::isFraud)
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .distinct()
                .limit(limit)
                .map(t -> t.originCustomer().name())
                .toList();
    }

    public BigDecimal fraudAmount(){
        BigDecimal total = new BigDecimal("0");
        return transactions.stream()
                .filter(Transaction::isFraud)
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<TransactionType, Long> findingFraudsByType(){
        return transactions.stream()
                .filter(Transaction::isFraud)
                .collect(Collectors.groupingBy(
                        Transaction::type, Collectors.counting()
                ));
    }
}
