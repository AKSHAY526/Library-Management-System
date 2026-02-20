package entities;

import java.time.LocalDate;

public class Reservation {
    private String reservationId;
    private String patronId;
    private String bookIsbn;
    private LocalDate reservationDate;

    public Reservation(String reservationId, String patronId, String bookIsbn) {
        this.reservationId = reservationId;
        this.patronId = patronId;
        this.bookIsbn = bookIsbn;
        this.reservationDate = LocalDate.now();
    }

    public String getReservationId() { return reservationId; }
    public String getPatronId() { return patronId; }
    public String getBookIsbn() { return bookIsbn; }
    public LocalDate getReservationDate() { return reservationDate; }

    @Override
    public String toString() {
        return "Reservation [id=" + reservationId + ", patronId=" + patronId +
                ", bookIsbn=" + bookIsbn + ", date=" + reservationDate + "]";
    }
}