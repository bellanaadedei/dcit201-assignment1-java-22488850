// Name: ISABELLA NAA DEDEI GODSON-AMAMOO
// Student ID: 22488850
// Question: 3 - Polymorphism (HourlyEmployee)

public class HourlyEmployee extends Employee {
    private static final double NORMAL_HOURS = 160;

    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String staffId, String name, double hourlyRate, double hoursWorked) {
        super(staffId, name, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() { return hoursWorked; }

    @Override
    public double calculatePay() {
        if (hoursWorked <= NORMAL_HOURS) {
            return hoursWorked * hourlyRate;
        }
        double overtime = hoursWorked - NORMAL_HOURS;
        return NORMAL_HOURS * hourlyRate + overtime * hourlyRate * 1.5;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
