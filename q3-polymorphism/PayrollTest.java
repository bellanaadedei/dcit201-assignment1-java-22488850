// Name: ISABELLA NAA DEDEI GODSON-AMAMOO
// Student ID: 22488850
// Question: 3 - Polymorphism (PayrollTest)

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("S001", "Akosua Owusu", 4500.00),
            new HourlyEmployee("H001", "Yaw Darko", 20.00, 180),     // 20 overtime hours
            new HourlyEmployee("H002", "Efua Sarpong", 20.00, 120),  // no overtime
            new CommissionEmployee("C001", "Nana Adjei", 2000.00, 50000.00, 0.05),
            new Intern("I001", "Kwame Asante")
        };

        System.out.println("Staff");
        for (Employee e : staff) {
            System.out.println(e);   // run-time polymorphism
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\nBonus for " + staff[3].getName() + " ");
        System.out.printf("Default bonus (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[3]));
        System.out.printf("Bonus at 15%%:        GHS %.2f%n", Payroll.calculateBonus(staff[3], 15));

        System.out.println("\ndescribe()");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
