public class Polymorphism {
    public static void main(String[] args) {
        
    }
}

class Animal2 {
    private String name;
    private int age;

    public Animal2() {
        name = "unknown";age=0;
    }

    public Animal2(String n, int a) {
        name = n;
        age=a;
    }

    public void eat() {
        System.out.println("Animal is eating");
    }

    @Override
    public String toString() {
        return "Name: "+name+", Age: "+age;
    }
}

class Dog2 extends Animal2 {
    private String owner;

    public Dog2() {
        super();
        owner = null;
    }

    public Dog2(String n, int a, String o) {
        super(n, a);
        owner = o;
    }

    @Override
    public void eat() {
        System.out.println("Dog is eating");
    }

    @Override
    public String toString() {
        return super.toString()+", Owner: "+owner;
    }
}
