/*
 * Author: Zia M
 * Date: Dec 04, 2026
 * Topic: person
 */
public class Person {
    private String name;
    private int yearOfBirth;

    public Person(String n, int y) {
        name=n;
        yearOfBirth=y;
    }

    @Override
    public String toString() {
        return "Name: "+name+", Year of Birth: "+yearOfBirth;
    }
}
