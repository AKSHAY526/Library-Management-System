package services;

import entities.Patron;
import entities.Transaction;
import Enum.PatronStatus;
import interfaces.IPatronService;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class PatronService implements IPatronService {
    private static final Logger logger = Logger.getLogger(PatronService.class.getName());
    private List<Patron> patrons = new ArrayList<>();

    public void addPatron(Patron patron) {
        patrons.add(patron);
        logger.info("Patron registered: " + patron.getPatronId());
    }

    public void removePatron(String patronId) {
        patrons.removeIf(p -> p.getPatronId().equals(patronId));
        logger.info("Patron removed: " + patronId);
    }

    // Update patron details
    public void updatePatron(Patron updatedPatron) {
        for (Patron p : patrons) {
            if (p.getPatronId().equals(updatedPatron.getPatronId())) {
                p.setName(updatedPatron.getName());
                p.setContactInfo(updatedPatron.getContactInfo());
                p.setMembershipDate(updatedPatron.getMembershipDate());
                p.setStatus(updatedPatron.getStatus());
                break;
            }
        }
    }

    // Find patron by ID
    public Patron getPatronById(String patronId) {
        return patrons.stream()
                .filter(p -> p.getPatronId().equals(patronId))
                .findFirst()
                .orElse(null);
    }

    // List all patrons
    public List<Patron> getAllPatrons() {
        return patrons;
    }

    // Get borrowing history
    public List<Transaction> getBorrowingHistory(String patronId) {
        Patron patron = getPatronById(patronId);
        return (patron != null) ? patron.getBorrowingHistory() : new ArrayList<>();
    }

    // Change patron status
    public void changeStatus(String patronId, PatronStatus status) {
        Patron patron = getPatronById(patronId);
        if (patron != null) {
            patron.setStatus(status);
        }
    }
}