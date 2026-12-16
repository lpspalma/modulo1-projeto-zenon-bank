package br.com.zenon.model;

import java.math.BigDecimal;
import java.util.Objects;

public record Customer (String name,BigDecimal oldBalance, BigDecimal newBalance) {

    public Customer {
        Objects.requireNonNull(name, "Field should not be null");
        Objects.requireNonNull(oldBalance, "Field should not be null");
        Objects.requireNonNull(newBalance, "Field should not be null");

        if (name.isBlank()) throw new IllegalArgumentException("Field should not be blank");
        if (oldBalance.signum() < 0 || newBalance.signum() < 0)
            throw new IllegalArgumentException("Amount cannot be negative");
    }
}
