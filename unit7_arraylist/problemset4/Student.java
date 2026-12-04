public class Student {
    private String name;
    private int studentNumber;
    private double average;

    public Student() {
        name="Unknown";studentNumber=0;average=0.0;
    }

    public Student(String n, int s, double a) {
        name=n;
        studentNumber=s;
        average=a;
    }

    public void displayStudent() {
        System.out.printf("Name: %s, Student Number: %d, Average: %.2f\n", name, studentNumber, average);
    }

    public boolean isHonourRoll() {
        return average >= 80;
    }
}
