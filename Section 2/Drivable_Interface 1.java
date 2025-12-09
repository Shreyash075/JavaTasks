package session2;
// Interface with two abstract methods
interface Drivable {
    void startEngine();
    void stopEngine();
}

// Class implementing the Drivable interface
class Car implements Drivable {

    @Override
    public void startEngine() {
        System.out.println("Car engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car engine stopped.");
    }
}

// Test class
public class Drivable_Interface {
    public static void main(String[] args) {
        Drivable myCar = new Car();  // Polymorphism

        myCar.startEngine();
        myCar.stopEngine();
    }
}
