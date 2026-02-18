import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

interface DailyAllowance {
    double calculateTotalAllowance();
    double getDailyRate();
    int getDaysRemaining();
}

class DailyAllowanceImpl implements DailyAllowance {
    private double dailyRate;
    private LocalDate startDate;
    private LocalDate endDate;

    public DailyAllowanceImpl(double dailyRate, LocalDate startDate, LocalDate endDate) {
        this.dailyRate = dailyRate;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    @Override
    public double calculateTotalAllowance() {
        long days = ChronoUnit.DAYS.between(startDate, endDate) + 1;
        return dailyRate * days;
    }

    @Override
    public double getDailyRate() {
        return dailyRate;
    }

    @Override
    public int getDaysRemaining() {
        long days = ChronoUnit.DAYS.between(startDate, endDate) + 1;
        return (int) days;
    }
}

public class DailyAllowanceDemo {
    public static void main(String[] args) {
        double dailyRate = 200.0;
        LocalDate startDate = LocalDate.of(2026, 2, 18);
        LocalDate endDate = LocalDate.of(2026, 4, 30);

        DailyAllowance allowance = new DailyAllowanceImpl(dailyRate, startDate, endDate);

        System.out.println("=========================================");
        System.out.println("  DAILY ALLOWANCE CALCULATOR");
        System.out.println("  (Single Interface Version)");
        System.out.println("=========================================");
        System.out.println("Start Date: " + startDate);
        System.out.println("End Date: " + endDate);
        System.out.println("Daily Rate: PHP " + allowance.getDailyRate());
        System.out.println("Days Remaining: " + allowance.getDaysRemaining());
        System.out.println("-----------------------------------");
        System.out.println("TOTAL ALLOWANCE: PHP " + allowance.calculateTotalAllowance());
        System.out.println("=========================================");
    }
}
