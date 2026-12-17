package br.com.zenon.repository;

import br.com.zenon.model.Transaction;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public interface TransactionRepository {

    Optional<Transaction> getTransactionByOriginCustomerName(String originCustomerName);
}
