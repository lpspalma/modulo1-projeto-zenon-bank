package br.com.zenon;

import br.com.zenon.model.Transaction;
import br.com.zenon.model.TransactionType;
import br.com.zenon.repository.TransactionListRepository;
import br.com.zenon.repository.TransactionMapRepository;
import br.com.zenon.repository.TransactionRepository;
import br.com.zenon.services.FraudAnalyzer;
import br.com.zenon.services.TransactionIngestor;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class Main {
    static void main() throws IOException {
        TransactionIngestor transactionIngestor = new TransactionIngestor();
        /*List<Transaction> transactions =
                transactionIngestor.getTransactions(
                        Path.of("zenon-fraud-detector","data","archive","PS_20174392719_1491204439457_log.csv"),
                        1000,
                        (line, exception) -> System.err.println("Erro " + line + " | " + exception)););
        transactions.stream().limit(10).forEach(System.out::println);
        IO.println(transactions.size());


        List<Transaction> transactions =
                    transactionIngestor.getTransactions(
                            Path.of("zenon-fraud-detector","data","archive","paysim_with_bad_data.csv"),
                            1000,
                            (line, exception) -> System.err.println("Erro " + line + " | " + exception));
        transactions.stream().limit(10).forEach(System.out::println);
        IO.println(transactions.size());


        List<Transaction> transactions =
                    transactionIngestor.getTransactions(
                            Path.of("zenon-fraud-detector","data","archive","paysim_with_bad_data.csv"),
                            1000,
                            (line, exception) -> System.err.println("Erro " + line + " | " + exception));
        transactions.stream().limit(10).forEach(IO::println);
        IO.println(transactions.size());*/

        List<Transaction> transactions =
                transactionIngestor.getTransactions(
                        Path.of("zenon-fraud-detector","data","archive","PS_20174392719_1491204439457_log.csv"),
                        100000,
                        (line, exception) -> System.err.println("Erro " + line + " | " + exception));

        TransactionRepository repository;
        repository = new TransactionListRepository(transactions);

        //worse scenario
        long start = System.nanoTime();
        String originName = "C1868032458";
        repository.getTransactionByOriginCustomerName(originName)
                .ifPresentOrElse(IO::println, () -> IO.println("Transação não encontrada para o cliente."));
        long end = System.nanoTime();
        long duration = end - start;
        IO.println(duration);

        repository = new TransactionMapRepository(transactions);

        //worse scenario
        start = System.nanoTime();
        repository.getTransactionByOriginCustomerName(originName)
                .ifPresentOrElse(IO::println, () -> IO.println("Transação não encontrada para o cliente."));
        end = System.nanoTime();
        IO.println(end - start);

        /*var fraudAnalyser = new FraudAnalyzer(transactions);
        IO.println("1. Total de Fraudes: "+ fraudAnalyser.isFraud());
        IO.println("2. Top 3 Fraudes de Maior Valor: ");
        fraudAnalyser.findingHighestFrauds(3).forEach(t->IO.println(t.amount()));
        IO.println("3. Clientes Suspeitos: ");
        List<String> suspectsClientList = fraudAnalyser.findingSuspectsClients(5);
        suspectsClientList.forEach(IO::println);
        IO.println("4. Prejuízo Total: "+ fraudAnalyser.fraudAmount());
        IO.println("5. Fraudes por Tipo: ");
        Map<TransactionType, Long> fraudsByType = fraudAnalyser.findingFraudsByType();
        fraudsByType.forEach((type, count) -> {
            IO.println("- " +type+ " : " +count);
        });*/


    }
}
