package interfaces;

import entities.Book;
import entities.Patron;
import entities.Transaction;

public interface ITransactionService {
    Transaction checkoutBook(Patron patron, Book book);
    Transaction returnBook(Patron patron, Book book);
}
