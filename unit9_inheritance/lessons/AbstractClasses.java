abstract class Person {
    protected String name;
    protected int age;

    public Person(String n, int a) {
        name = n;
        age = a;
    }

    public abstract void work();

    public void changeName(String n) {
        name = n;
    }

    @Override
    public String toString() {
        return "Name: "+name+", Age: "+age;
    }
}

class Employee extends Person {
    protected int id;

    public Employee(String n, int a, int id) {
        super(n, a);
        this.id = id;
    }

    public void work() {
        if (id == 0) {
            System.out.println("Not working");
        } else {
            System.out.println("Working as an employee");
        }
    }

    @Override
    public String toString() {
        return super.toString()+", ID: "+id;
    }
}

public class AbstractClasses {
    public static void main(String[] args) {
        Person red = new Employee("Red", 28, 76);
        System.out.println(red);
    }
}
