package services;

import entities.Book;
import Enum.BookStatus;
import interfaces.IBookService;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class BookService implements IBookService {
    private static final Logger logger = Logger.getLogger(BookService.class.getName());
    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        if (searchByIsbn(book.getIsbn()) == null) {
            books.add(book);
            logger.info("Book added: " + book.getIsbn());
        } else {
            logger.warning("Duplicate ISBN: " + book.getIsbn());
            throw new IllegalStateException("Book with ISBN " + book.getIsbn() + " already exists.");
        }
    }

    public void removeBook(String isbn) {
        books.removeIf(b -> b.getIsbn().equals(isbn));
        logger.info("Book removed: " + isbn);
    }

    // Update book details
    public void updateBook(Book updatedBook) {
        for (Book b : books) {
            if (b.getIsbn().equals(updatedBook.getIsbn())) {
                b.setTitle(updatedBook.getTitle());
                b.setAuthor(updatedBook.getAuthor());
                b.setPublicationYear(updatedBook.getPublicationYear());
                b.setStatus(updatedBook.getStatus());
                break;
            }
        }
    }

    // Search by ISBN
    public Book searchByIsbn(String isbn) {
        return books.stream()
                .filter(b -> b.getIsbn().equals(isbn))
                .findFirst()
                .orElse(null);
    }

    // Search by Title
    public List<Book> searchByTitle(String title) {
        return books.stream()
                .filter(b -> b.getTitle().equalsIgnoreCase(title))
                .collect(Collectors.toList());
    }

    // Search by Author
    public List<Book> searchByAuthor(String author) {
        return books.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }

    // Search by Status
    public List<Book> searchByStatus(BookStatus status) {
        return books.stream()
                .filter(b -> b.getStatus() == status)
                .collect(Collectors.toList());
    }

    // Set book status by ISBN
    public void setBookStatus(String isbn, BookStatus status) {
        Book book = searchByIsbn(isbn);
        if (book != null) {
            book.setStatus(status);
        } else {
            throw new IllegalStateException("Book with ISBN " + isbn + " not found.");
        }
    }

    // Get book status by ISBN
    public BookStatus getBookStatus(String isbn) {
        Book book = searchByIsbn(isbn);
        return (book != null) ? book.getStatus() : null;
    }

    // List all books
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }
}