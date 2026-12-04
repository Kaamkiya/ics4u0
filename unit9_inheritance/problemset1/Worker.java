public class Worker {
    protected String name;
    protected double salaryRate;

    public Worker(String n, double s) {
        name=n;salaryRate=s;
    }

    @Override
    public String toString() {
        return "Name: "+name+", SalaryRate: "+salaryRate;
    }
}
