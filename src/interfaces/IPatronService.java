package interfaces;

import entities.Patron;
import entities.Transaction;
import Enum.PatronStatus;
import java.util.List;

public interface IPatronService {
    void addPatron(Patron patron);
    void removePatron(String patronId);
    void updatePatron(Patron updatedPatron);
    Patron getPatronById(String patronId);
    List<Patron> getAllPatrons();
    List<Transaction> getBorrowingHistory(String patronId);
    void changeStatus(String patronId, PatronStatus status);
}
