public class WorkerTester {
    public static void main(String[] args) {
        HourlyWorker h = new HourlyWorker("phat", 10000);
        SalariedWorker s = new SalariedWorker("gus", 5000);

        System.out.println(h.computePay(601));
        System.out.println(s.computePay(601));
    }
}
