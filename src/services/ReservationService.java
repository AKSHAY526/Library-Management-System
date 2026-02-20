package services;

import entities.Reservation;
import entities.Book;
import entities.Patron;
import Enum.BookStatus;
import interfaces.IReservationService;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class ReservationService implements IReservationService {
    private List<Reservation> reservations = new ArrayList<>();

    // Make a reservation
    public Reservation reserveBook(Patron patron, Book book) {
        if (book.getStatus() == BookStatus.AVAILABLE) {
            throw new IllegalStateException("Book is available, no need to reserve.");
        }

        // Prevent duplicate reservation
        boolean alreadyReserved = reservations.stream()
                .anyMatch(r -> r.getBookIsbn().equals(book.getIsbn()) &&
                        r.getPatronId().equals(patron.getPatronId()));
        if (alreadyReserved) {
            throw new IllegalStateException("Patron already reserved this book.");
        }

        Reservation reservation = new Reservation(UUID.randomUUID().toString(),
                patron.getPatronId(),
                book.getIsbn());
        reservations.add(reservation);
        book.setStatus(BookStatus.RESERVED);
        return reservation;
    }

    // Get reservations for a book
    public List<Reservation> getReservationsByBook(String isbn) {
        return reservations.stream()
                .filter(r -> r.getBookIsbn().equals(isbn))
                .collect(Collectors.toList());
    }

    // Get reservations for a patron
    public List<Reservation> getReservationsByPatron(String patronId) {
        return reservations.stream()
                .filter(r -> r.getPatronId().equals(patronId))
                .collect(Collectors.toList());
    }

    // Get next reservation for a book (FIFO)
    public Reservation getNextReservation(String isbn) {
        return reservations.stream()
                .filter(r -> r.getBookIsbn().equals(isbn))
                .findFirst()
                .orElse(null);
    }

    // Remove a specific reservation
    public void removeReservation(String reservationId) {
        reservations.removeIf(r -> r.getReservationId().equals(reservationId));
    }

    // Clear all reservations for a book
    public void clearReservation(String isbn) {
        reservations.removeIf(r -> r.getBookIsbn().equals(isbn));
    }
}