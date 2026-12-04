public class Employee {
    protected String name;
    protected double salary;

    public Employee(String n, double s) {
        name=n;salary=s;
    }

    @Override
    public String toString() {
        return "Name: "+name+", Salary: "+salary;
    }
}
