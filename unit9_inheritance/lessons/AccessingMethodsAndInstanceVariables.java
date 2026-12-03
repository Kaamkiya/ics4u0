public class AccessingMethodsAndInstanceVariables {
    public static void main(String[] args) {
        Car c = new Car();
        c.printInfo();
        c.compareSpeeds();
    }
}

class Vehicle {
    protected int maxSpeed = 120;

    public void printInfo() {
        System.out.println("Vehicle max speed is: "+maxSpeed);
    }
}

class Car extends Vehicle {
    protected int maxSpeed = 180;

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.print("Car max speed is: "+maxSpeed);
    }

    public void compareSpeeds() {
        System.out.println("Vehicle speed: "+super.maxSpeed);
        System.out.println("Car speed: "+this.maxSpeed);
    }
}
