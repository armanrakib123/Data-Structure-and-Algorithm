final class Vehicle {
    final int wheels = 4;

    final void engine() {
        System.out.println("Engine start");
    }
}

public class FinalExample {
    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        System.out.println("Wheels: " + v.wheels);
        v.engine();
    }
}