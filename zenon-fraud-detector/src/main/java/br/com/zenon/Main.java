package br.com.zenon;

import br.com.zenon.model.Customer;
import br.com.zenon.model.Transaction;
import br.com.zenon.model.TransactionType;
import br.com.zenon.services.TransactionIngestor;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.List;

public class Main {
    static void main() throws IOException {
        TransactionIngestor transactionIngestor = new TransactionIngestor();
        /*List<Transaction> transactions =
                transactionIngestor.getTransactions(
                        Path.of("zenon-fraud-detector","data","archive","PS_20174392719_1491204439457_log.csv"),
                        1000);
        transactions.stream().limit(10).forEach(System.out::println);
        IO.println(transactions.size());*/


        List<Transaction> transactions =
                    transactionIngestor.getTransactions(
                            Path.of("zenon-fraud-detector","data","archive","paysim_with_bad_data.csv"),
                            1000,
                            (line, exception) -> System.err.println("Erro " + line + " | " + exception));
        transactions.stream().limit(10).forEach(System.out::println);
        IO.println(transactions.size());

    }
}
