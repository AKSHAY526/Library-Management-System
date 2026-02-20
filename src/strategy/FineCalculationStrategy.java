package strategy;

import java.time.LocalDate;

public interface FineCalculationStrategy {
    double calculateFine(LocalDate dueDate, LocalDate returnDate);
}
