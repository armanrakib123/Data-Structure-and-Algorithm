public class StaticNestedExample {

    static class StaticNested {
        void display() {
            System.out.println("Inside Static Nested Class");
        }
    }

    public static void main(String[] args) {
        StaticNestedExample.StaticNested obj = new StaticNestedExample.StaticNested();
        obj.display();
    }
}
