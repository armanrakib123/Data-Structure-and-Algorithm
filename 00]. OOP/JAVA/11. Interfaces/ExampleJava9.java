interface Calculator {
    default void add() {
        show("Adding...");
    }

    default void subtract() {
        show("Subtracting...");
    }

    private void show(String msg) {
        System.out.println(msg);
    }

    static void info() {
        display("Calculator Interface");
    }

    private static void display(String msg) {
        System.out.println(msg);
    }
}
