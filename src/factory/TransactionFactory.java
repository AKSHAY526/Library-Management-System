package factory;

import entities.Transaction;
import Enum.TransactionStatus;

import java.time.LocalDate;
import java.util.UUID;

public class TransactionFactory {

    public static Transaction createCheckoutTransaction(String patronId, String bookIsbn) {
        Transaction tx = new Transaction(
                UUID.randomUUID().toString(),
                patronId,
                bookIsbn,
                LocalDate.now(),
                LocalDate.now().plusDays(14),
                TransactionStatus.ACTIVE
        );
        return tx;
    }
}
