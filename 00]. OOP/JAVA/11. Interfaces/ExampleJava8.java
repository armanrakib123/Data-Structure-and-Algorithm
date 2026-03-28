interface Vehicle {
    void start();

    default void fuel() {
        System.out.println("Default fuel: Petrol");
    }

    static void info() {
        System.out.println("Vehicle Interface");
    }
}

class Car implements Vehicle {
    public void start() {
        System.out.println("Car started");
    }
}

public class ExampleJava8 {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
        c.fuel();

        Vehicle.info();
    }
}