import java.util.*;

public class StudentTester {
    public static void main(String[] args) {
        ArrayList<Student> s = new ArrayList<>();

        s.add(new Student("red", 1, 45.0));
        s.add(new Student("orange", 2, 50.0));
        s.add(new Student("yellow", 3, 55.0));
        s.add(new Student("green", 4, 60.0));
        s.add(new Student("blue", 5, 65.0));

        for (Student t:s) {
            t.displayStudent();
            System.out.println("Is honour roll: "+t.isHonourRoll());
        }
    }
}
