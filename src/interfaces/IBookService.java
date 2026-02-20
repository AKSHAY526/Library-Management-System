package interfaces;

import entities.Book;
import Enum.BookStatus;
import java.util.List;

public interface IBookService {
    void addBook(Book book);
    void removeBook(String isbn);
    void updateBook(Book updatedBook);
    Book searchByIsbn(String isbn);
    List<Book> searchByTitle(String title);
    List<Book> searchByAuthor(String author);
    List<Book> searchByStatus(BookStatus status);
    List<Book> getAllBooks();
}
