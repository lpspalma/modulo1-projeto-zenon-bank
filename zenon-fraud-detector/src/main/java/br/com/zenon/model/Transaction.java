package br.com.zenon.model;

import java.math.BigDecimal;

/**
 * @param step Maps a unit of time in the real world. In this case 1 step is 1 hour of time.
 */
public record Transaction(int step, TransactionType type, BigDecimal amount, Customer originCustomer,
                          Customer recipientCustomer, boolean isFraud, boolean isFlaggedFraud) {
}
