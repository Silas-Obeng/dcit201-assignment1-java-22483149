// Name: Silas Obeng
// Student ID: 22483149
// Question 3

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200);
    }
    @Override
    public String getRole() { return "Intern"; }
}