package entities;

import Enum.BookStatus;

public class Book {
    private String title;
    private String author;
    private String isbn;
    private int publicationYear;
    private BookStatus status;

    // Constructor
    public Book(String title, String author, String isbn, int publicationYear) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.status = BookStatus.AVAILABLE; // default when added
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public int getPublicationYear() { return publicationYear; }
    public void setPublicationYear(int publicationYear) { this.publicationYear = publicationYear; }

    public BookStatus getStatus() { return status; }
    public void setStatus(BookStatus status) { this.status = status; }

    // Convenience methods
    public void markBorrowed() { this.status = BookStatus.BORROWED; }
    public void markReturned() { this.status = BookStatus.AVAILABLE; }
    public void markReserved() { this.status = BookStatus.RESERVED; }
    public void markLost() { this.status = BookStatus.LOST; }

    @Override
    public String toString() {
        return "Book [title=" + title + ", author=" + author +
                ", isbn=" + isbn + ", publicationYear=" + publicationYear +
                ", status=" + status + "]";
    }
}