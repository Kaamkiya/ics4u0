public class Manager extends Employee {
    protected String department;

    public Manager(String n, double s, String d) {
        super(n,s);department=d;
    }

    @Override
    public String toString() {
        return super.toString()+", Manager of Department: "+department;
    }
}
