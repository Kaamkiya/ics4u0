public class Constructors {
    public static void main(String[] args) {
        BabyDog b = new BabyDog();
    }
}

class Animal {
    String name;
    int age;

    public Animal() {
        System.out.println("You are in the default constructor of Animal class.");
    }

    public Animal(String n, int a) {
        name=n;
        age=a;
    }

    public void eat() {
        System.out.println("Animal is eating");
    }

    public void sleep() {
        System.out.println("Animal is sleeping");
    }
}

class Dog extends Animal {
    String ownerName;

    public Dog() {
        super();
        System.out.println("You are in the default constructor of Dog class");
    }

    public Dog(String n, int a, String o) {
        super(n, a);
        ownerName = o;
        System.out.println("You are in the overloaded constructor of the Dog class");
    }
}

class BabyDog extends Dog {
    boolean needsMilk;

    public BabyDog() {
        super();
        System.out.println("You are in the default constructor of the BabyDog class");
    }

    public BabyDog(String n, int a, String o, boolean m) {
        super(n, a, o);
        needsMilk = m;
        System.out.println("You are in the overloaded constructor of the BabyDog class");
    }
}
