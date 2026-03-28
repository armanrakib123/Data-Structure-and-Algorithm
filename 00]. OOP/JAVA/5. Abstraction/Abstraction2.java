abstract class Shape {
    abstract double area();
}

class Rectangle extends Shape {
    double length, width;
    Rectangle(double l, double w) {
        length = l;
        width = w;
    }
    double area() {
        return length * width;
    }
}

class Circle extends Shape {
    double radius;
    Circle(double r) {
        radius = r;
    }
    double area() {
        return Math.PI * radius * radius;
    }
}

public class Abstraction2 {
    public static void main(String[] args) {
        Shape s1 = new Rectangle(5, 3);
        Shape s2 = new Circle(2);
        System.out.println("Rectangle Area: " + s1.area());
        System.out.println("Circle Area: " + s2.area());
    }
}