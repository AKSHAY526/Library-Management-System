package interfaces;

import entities.Book;
import entities.Patron;
import entities.Reservation;
import java.util.List;

public interface IReservationService {
    Reservation reserveBook(Patron patron, Book book);
    List<Reservation> getReservationsByBook(String isbn);
    List<Reservation> getReservationsByPatron(String patronId);
    Reservation getNextReservation(String isbn);
    void removeReservation(String reservationId);
    void clearReservation(String isbn);
}
