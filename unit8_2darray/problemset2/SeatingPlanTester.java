public class SeatingPlanTester {
    public static void main(String[] args) {
        SeatingPlan[][] s = new SeatingPlan[3][3];
        s[0][0] = new SeatingPlan("Maria", 0, 0);
        s[0][1] = new SeatingPlan("Minoo", 0, 1);
        s[0][2] = new SeatingPlan("Ali", 0, 2);
        s[1][0] = new SeatingPlan("John", 1, 0);
        s[1][1] = new SeatingPlan("Reza", 1, 1);
        s[1][2] = new SeatingPlan("Mahin", 1, 2);
        s[2][0] = new SeatingPlan("Maria", 2, 0);
        s[2][1] = new SeatingPlan("Mina", 2, 1);
        s[2][2] = new SeatingPlan("Tara", 2, 2);

        for (SeatingPlan[] q:s) {
            for (SeatingPlan r:q) {
                System.out.print(r+"\t");
            }
            System.out.println();
        }
    }
}
