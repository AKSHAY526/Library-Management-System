package services;

import entities.Book;
import entities.Patron;
import entities.Transaction;
import Enum.BookStatus;
import Enum.TransactionStatus;
import Enum.PatronStatus;
import interfaces.ITransactionService;
import factory.TransactionFactory;
import strategy.FineCalculationStrategy;
import strategy.PerDayFineStrategy;
import java.time.LocalDate;
import java.util.logging.Logger;

public class TransactionService implements ITransactionService {
    private static final Logger logger = Logger.getLogger(TransactionService.class.getName());
    private FineCalculationStrategy fineStrategy;

    public TransactionService() {
        this.fineStrategy = new PerDayFineStrategy(2.0); // default: 2 units/day
    }

    public TransactionService(FineCalculationStrategy fineStrategy) {
        this.fineStrategy = fineStrategy;
    }

    // Checkout workflow
    public Transaction checkoutBook(Patron patron, Book book) {
        // Step 2: Check book availability
        if (book.getStatus() != BookStatus.AVAILABLE) {
            throw new IllegalStateException("Book is not available for checkout.");
        }

        // Step 3: Validate patron
        if (patron.getStatus() != PatronStatus.ACTIVE) {
            throw new IllegalStateException("Patron is not active.");
        }

        // Step 4: Create transaction via factory
        Transaction tx = TransactionFactory.createCheckoutTransaction(patron.getPatronId(), book.getIsbn());

        // Step 5: Update book status
        book.markBorrowed();

        // Step 6: Update patron history
        patron.getBorrowingHistory().add(tx);
        logger.info("Checkout: patron=" + patron.getPatronId() + " isbn=" + book.getIsbn());
        return tx;
    }

    // Return workflow
    public Transaction returnBook(Patron patron, Book book) {
        // Step 1: Find active transaction
        Transaction activeTx = patron.getBorrowingHistory().stream()
                .filter(tx -> tx.getBookIsbn().equals(book.getIsbn())
                        && tx.getStatus() == TransactionStatus.ACTIVE)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No active transaction found for this book."));

        // Step 2: Update transaction
        LocalDate today = LocalDate.now();
        activeTx.setReturnDate(today);

        double fine = fineStrategy.calculateFine(activeTx.getDueDate(), today);
        activeTx.setFineAmount(fine);
        activeTx.setStatus(fine > 0 ? TransactionStatus.OVERDUE : TransactionStatus.RETURNED);

        // Step 3: Update book status
        book.markReturned();
        logger.info("Return: patron=" + patron.getPatronId() + " isbn=" + book.getIsbn() + " fine=" + activeTx.getFineAmount());
        return activeTx;
    }
}