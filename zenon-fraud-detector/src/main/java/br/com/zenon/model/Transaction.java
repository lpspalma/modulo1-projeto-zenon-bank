package br.com.zenon.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * @param step Maps a unit of time in the real world. In this case 1 step is 1 hour of time.
 */
public record Transaction(int step, TransactionType type, BigDecimal amount, Customer originCustomer,
                          Customer recipientCustomer, boolean isFraud, boolean isFlaggedFraud) {
    public Transaction {
        Objects.requireNonNull(type, "Field should not be null");
        Objects.requireNonNull(amount, "Field should not be null");
        Objects.requireNonNull(originCustomer, "Field should not be null");
        Objects.requireNonNull(recipientCustomer, "Field should not be null");

        if(step < 1){
            throw new IllegalArgumentException("Step must be >= 1");
        }

        if (amount.signum() < 0){
            throw new IllegalArgumentException("Amount cannot be negative");
        }
    }
}
