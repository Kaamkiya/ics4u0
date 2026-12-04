/*
 * Author: Zia M
 * Date: Dec 04, 2026
 * Topic: person
 */
public class Instructor extends Person {
    private double salary;

    public Instructor(String n, int y, double m) {
        super(n, y);
        salary=m;
    }

    @Override
    public String toString() {
        return super.toString() + ", Salary: "+salary;
    }
}
