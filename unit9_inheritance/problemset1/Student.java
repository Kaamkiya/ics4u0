/*
 * Author: Zia M
 * Date: Dec 04, 2026
 * Topic: person
 */
public class Student extends Person {
    private String major;

    public Student(String n, int y, String m) {
        super(n, y);
        major=m;
    }

    @Override
    public String toString() {
        return super.toString() + ", Major: "+major;
    }
}
