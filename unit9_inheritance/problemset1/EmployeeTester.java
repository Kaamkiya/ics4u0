public class EmployeeTester {
    public static void main(String[] args) {
        Manager m = new Manager("ghada", 10000, "kilos");
        Executive e = new Executive("salope", 20000, "grammes");

        System.out.println(m);
        System.out.println(e);
    }
}
