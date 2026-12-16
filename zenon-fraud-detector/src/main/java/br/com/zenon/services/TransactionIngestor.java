package br.com.zenon.services;

import br.com.zenon.model.Customer;
import br.com.zenon.model.Transaction;
import br.com.zenon.model.TransactionType;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

public class TransactionIngestor {
    public List<Transaction> getTransactions(Path filePath, int limit, BiConsumer<String, RuntimeException> errorHandler) throws IOException {
        List<Transaction> transactions = new ArrayList<>(limit);
        try(BufferedReader reader = Files.newBufferedReader(filePath)){
            //Skip CSV header
            reader.readLine();
            String line;
            while(transactions.size() < limit && (line = reader.readLine()) != null){
                try {
                    String[] columns = line.split(",", -1);
                    Transaction transaction = new Transaction(
                            Integer.parseInt(columns[0]),
                            TransactionType.valueOf(columns[1]),
                            new BigDecimal(columns[2]),
                            new Customer(columns[3], new BigDecimal(columns[4]), new BigDecimal(columns[5])),
                            new Customer(columns[6], new BigDecimal(columns[7]), new BigDecimal(columns[8])),
                            columns[9].equals("1"),
                            columns[10].equals("1")
                    );
                    transactions.add(transaction);
                } catch (RuntimeException ex){
                    errorHandler.accept(line, ex);
                }
            }
        }

        return transactions;
    }
}
