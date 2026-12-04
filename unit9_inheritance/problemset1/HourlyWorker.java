public class HourlyWorker {
    public HourlyWorker(String n, double s) {
        super(n, s);
    }

    public double computePay(int hours) {
        if (hours > 40) {
            return 40*salaryRate + (hours-40)*salaryRate*1.5;
        }
        return hours*salaryRate;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
