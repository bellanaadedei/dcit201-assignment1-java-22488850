// Name: ISABELLA NAA DEDEI GODSON-AMAMOO
// Student ID: 22488850
// Question: 3 - Polymorphism (Intern)

public class Intern extends Employee {
    private static final double STIPEND = 1200.0;

    public Intern(String staffId, String name) {
        super(staffId, name, STIPEND);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
