// Name: ISABELLA NAA DEDEI GODSON-AMAMOO
// Student ID: 22488850
// Question: 3 - Polymorphism (CommissionEmployee)

public class CommissionEmployee extends Employee {
    private final double salesTotal;
    private final double commissionRate;

    public CommissionEmployee(String staffId, String name, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(staffId, name, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() { return salesTotal; }

    @Override
    public double calculatePay() {
        return super.calculatePay() + salesTotal * commissionRate;
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}
