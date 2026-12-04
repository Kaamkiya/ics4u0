public class Executive extends Manager {
    public Executive(String n, double s, String d) {
        super(n,s,d);
    }

    @Override
    public String toString() {
        return "Name: "+name+", Salary: "+salary+", Executive of Department: "+department;
    }
}
