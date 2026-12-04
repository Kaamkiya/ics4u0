public class SalariedWorker {
    public SalariedWorker(String n, double s) {
        super(n, s);
    }

    public double computePay(int hours) {
        return 40*super.salaryRate;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
