// Name: ISABELLA NAA DEDEI GODSON-AMAMOO
// Student ID: 22488850
// Question: 3 - Polymorphism (Employee)

public class Employee {
    private final String name;
    private final String staffId;
    private final double monthlySalary;

    public Employee(String staffId, String name, double monthlySalary) {
        this.staffId = staffId;
        this.name = name;
        this.monthlySalary = monthlySalary;
    }

    public String getName() { return name; }
    public String getStaffId() { return staffId; }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s - GHS %.2f", staffId, name, getRole(), calculatePay());
    }
}
