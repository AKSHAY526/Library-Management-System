package strategy;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PerDayFineStrategy implements FineCalculationStrategy {
    private final double ratePerDay;

    public PerDayFineStrategy(double ratePerDay) {
        this.ratePerDay = ratePerDay;
    }

    @Override
    public double calculateFine(LocalDate dueDate, LocalDate returnDate) {
        if (!returnDate.isAfter(dueDate)) return 0.0;
        long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
        return daysLate * ratePerDay;
    }
}
