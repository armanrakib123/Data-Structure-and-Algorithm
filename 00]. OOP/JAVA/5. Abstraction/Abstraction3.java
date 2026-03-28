interface Printer {
    void print();
}

class HPPrinter implements Printer {
    public void print() {
        System.out.println("Printing from HP Printer");
    }
}

class CanonPrinter implements Printer {
    public void print() {
        System.out.println("Printing from Canon Printer");
    }
}

public class Abstraction3 {
    public static void main(String[] args) {
        Printer p1 = new HPPrinter();
        Printer p2 = new CanonPrinter();
        p1.print();
        p2.print();
    }
}
