package services;

import entities.Book;
import entities.Patron;
import entities.Transaction;
import entities.Reservation;
import Enum.BookStatus;
import Enum.PatronStatus;
import interfaces.IBookService;
import interfaces.IPatronService;
import interfaces.ITransactionService;
import interfaces.IReservationService;
import observer.BookAvailableObserver;

import java.util.ArrayList;
import java.util.List;

public class LibraryManager {
    private IBookService bookService;
    private IPatronService patronService;
    private ITransactionService transactionService;
    private IReservationService reservationService;
    private List<BookAvailableObserver> observers = new ArrayList<>();

    public LibraryManager(IBookService bookService,
                          IPatronService patronService,
                          ITransactionService transactionService,
                          IReservationService reservationService) {
        this.bookService = bookService;
        this.patronService = patronService;
        this.transactionService = transactionService;
        this.reservationService = reservationService;
    }

    public void addObserver(BookAvailableObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(String isbn, String patronId) {
        for (BookAvailableObserver observer : observers) {
            observer.onBookAvailable(isbn, patronId);
        }
    }

    // --- Patron Operations ---
    public void registerPatron(Patron patron) {
        patron.setStatus(PatronStatus.ACTIVE);
        patronService.addPatron(patron);
    }

    public Patron getPatronById(String patronId) {
        return patronService.getPatronById(patronId);
    }

    public void deletePatron(String patronId) {
        patronService.removePatron(patronId);
    }

    public List<Transaction> getPatronHistory(String patronId) {
        return patronService.getBorrowingHistory(patronId);
    }

    // --- Book Operations ---
    public void addBook(Book book) {
        book.setStatus(BookStatus.AVAILABLE);
        bookService.addBook(book);
    }

    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    public Book searchByIsbn(String isbn) {
        return bookService.searchByIsbn(isbn);
    }

    public void deleteBook(String isbn) {
        bookService.removeBook(isbn);
    }

    public List<Book> searchBooksByTitle(String title) {
        return bookService.searchByTitle(title);
    }

    public List<Book> searchBooksByAuthor(String author) {
        return bookService.searchByAuthor(author);
    }

    // --- Transaction Operations ---
    public Transaction checkoutBook(String patronId, String isbn) {
        Patron patron = patronService.getPatronById(patronId);
        Book book = bookService.searchByIsbn(isbn);

        if (patron == null || book == null) {
            throw new IllegalStateException("Patron or Book not found.");
        }

        return transactionService.checkoutBook(patron, book);
    }

    public Transaction returnBook(String patronId, String isbn) {
        Patron patron = patronService.getPatronById(patronId);
        Book book = bookService.searchByIsbn(isbn);

        if (patron == null || book == null) {
            throw new IllegalStateException("Patron or Book not found.");
        }

        Transaction tx = transactionService.returnBook(patron, book);

        // Auto-assign to next reservation if exists
        Reservation nextReservation = reservationService.getNextReservation(isbn);
        if (nextReservation != null) {
            Patron reservedPatron = patronService.getPatronById(nextReservation.getPatronId());
            Transaction autoCheckout = transactionService.checkoutBook(reservedPatron, book);
            reservationService.removeReservation(nextReservation.getReservationId());
            notifyObservers(isbn, reservedPatron.getPatronId());
            System.out.println("Auto-assigned book to reserved patron: " + reservedPatron.getName());
            return autoCheckout;
        }

        return tx;
    }

    // --- Reservation Operations ---
    public Reservation reserveBook(String patronId, String isbn) {
        Patron patron = patronService.getPatronById(patronId);
        Book book = bookService.searchByIsbn(isbn);

        if (patron == null || book == null) {
            throw new IllegalStateException("Patron or Book not found.");
        }

        return reservationService.reserveBook(patron, book);
    }

    public List<Reservation> getReservationsByBook(String isbn) {
        return reservationService.getReservationsByBook(isbn);
    }

    public List<Reservation> getReservationsByPatron(String patronId) {
        return reservationService.getReservationsByPatron(patronId);
    }

    public void cancelReservation(String reservationId) {
        reservationService.removeReservation(reservationId);
    }
}