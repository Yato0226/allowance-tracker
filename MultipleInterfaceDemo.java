import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

interface DailyAllowance {
    double calculateTotalAllowance();
    double getDailyRate();
    int getDaysRemaining();
}

interface SemesterTracker {
    double calculateSemesterAllowance(int semesterNumber);
    int getWeeksPerSemester();
    double getWeeklyRate();
    double getTotalForAllSemesters();
}

class MultipleInterfaceImpl implements DailyAllowance, SemesterTracker {
    private double dailyRate;
    private double weeklyRate;
    private LocalDate startDate;
    private LocalDate endDate;
    private final int weeksPerSemester = 18;
    private final int totalSemesters = 6;
    private final double increasePercentage = 0.03;

    public MultipleInterfaceImpl(double dailyRate, double weeklyRate, LocalDate startDate, LocalDate endDate) {
        this.dailyRate = dailyRate;
        this.weeklyRate = weeklyRate;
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

    @Override
    public double calculateSemesterAllowance(int semesterNumber) {
        if (semesterNumber < 1 || semesterNumber > totalSemesters) {
            return 0;
        }
        int increaseIntervals = (semesterNumber - 1) / 2;
        double adjustedRate = weeklyRate * Math.pow(1 + increasePercentage, increaseIntervals);
        return adjustedRate * weeksPerSemester;
    }

    @Override
    public int getWeeksPerSemester() {
        return weeksPerSemester;
    }

    @Override
    public double getWeeklyRate() {
        return weeklyRate;
    }

    @Override
    public double getTotalForAllSemesters() {
        double total = 0;
        for (int i = 1; i <= totalSemesters; i++) {
            total += calculateSemesterAllowance(i);
        }
        return total;
    }

    public void displaySemesterBreakdown() {
        System.out.println("\n  SEMESTER ALLOWANCE BREAKDOWN");
        System.out.println("-----------------------------------");
        for (int i = 1; i <= totalSemesters; i++) {
            int increaseIntervals = (i - 1) / 2;
            double percentageIncrease = increaseIntervals * 3;
            double currentRate = weeklyRate * Math.pow(1 + increasePercentage, increaseIntervals);
            System.out.printf("  Semester %d: PHP %.2f/week x %d weeks = PHP %.2f  (+%d%%)%n",
                    i, currentRate, weeksPerSemester, calculateSemesterAllowance(i), (int)percentageIncrease);
        }
    }
}

public class MultipleInterfaceDemo {
    public static void main(String[] args) {
        double dailyRate = 200.0;
        double weeklyRate = 1500.0;
        LocalDate startDate = LocalDate.of(2026, 2, 18);
        LocalDate endDate = LocalDate.of(2026, 4, 30);

        MultipleInterfaceImpl tracker = new MultipleInterfaceImpl(dailyRate, weeklyRate, startDate, endDate);

        System.out.println("=========================================");
        System.out.println("  MULTIPLE INTERFACE IMPLEMENTATION");
        System.out.println("  (Daily Allowance + Semester Tracker)");
        System.out.println("=========================================");

        System.out.println("\n  DAILY ALLOWANCE (Interface 1)");
        System.out.println("-----------------------------------");
        System.out.println("Start Date: " + startDate);
        System.out.println("End Date: " + endDate);
        System.out.println("Daily Rate: PHP " + tracker.getDailyRate());
        System.out.println("Days Remaining: " + tracker.getDaysRemaining());
        System.out.println("TOTAL: PHP " + tracker.calculateTotalAllowance());

        System.out.println("\n  SEMESTER TRACKER (Interface 2)");
        System.out.println("-----------------------------------");
        System.out.println("Weeks per Semester: " + tracker.getWeeksPerSemester());
        System.out.println("Base Weekly Rate: PHP " + tracker.getWeeklyRate());
        System.out.println("Total Semesters: 6");
        System.out.println("Increase: 3% every 2 semesters");

        tracker.displaySemesterBreakdown();

        System.out.println("-----------------------------------");
        System.out.println("TOTAL 6-SEMESTER ALLOWANCE: PHP " + tracker.getTotalForAllSemesters());
        System.out.println("=========================================");
    }
}
