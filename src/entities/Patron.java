package entities;

import Enum.PatronStatus;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Patron {
    private String patronId;
    private String name;
    private String contactInfo;
    private LocalDate membershipDate;
    private PatronStatus status;
    private List<Transaction> borrowingHistory; // must be initialized

    // Constructor
    public Patron(String patronId, String name, String contactInfo, LocalDate membershipDate, PatronStatus status) {
        this.patronId = patronId;
        this.name = name;
        this.contactInfo = contactInfo;
        this.membershipDate = membershipDate;
        this.status = status;
        this.borrowingHistory = new ArrayList<>();
    }


    // Getters and Setters
    public String getPatronId() { return patronId; }
    public void setPatronId(String patronId) { this.patronId = patronId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getContactInfo() { return contactInfo; }
    public void setContactInfo(String contactInfo) { this.contactInfo = contactInfo; }

    public LocalDate getMembershipDate() { return membershipDate; }
    public void setMembershipDate(LocalDate membershipDate) { this.membershipDate = membershipDate; }

    public PatronStatus getStatus() { return status; }
    public void setStatus(PatronStatus status) { this.status = status; }

    public List<Transaction> getBorrowingHistory() { return borrowingHistory; }
    public void setBorrowingHistory(List<Transaction> borrowingHistory) { this.borrowingHistory = borrowingHistory; }

    // Convenience methods
    public void activate() { this.status = PatronStatus.ACTIVE; }
    public void deactivate() { this.status = PatronStatus.INACTIVE; }
    public void ban() { this.status = PatronStatus.BANNED; }

    @Override
    public String toString() {
        return "Patron [id=" + patronId + ", name=" + name +
                ", contact=" + contactInfo + ", status=" + status +
                ", membershipDate=" + membershipDate + "]";
    }
}