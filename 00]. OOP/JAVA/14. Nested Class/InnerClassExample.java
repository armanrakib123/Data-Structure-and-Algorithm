public class InnerClassExample {
    
    class Inner {
        void display() {
            System.out.println("Inside Non-static (Inner) Class");
        }
    }

    public static void main(String[] args) {
        InnerClassExample outer = new InnerClassExample();
        InnerClassExample.Inner inner = outer.new Inner();
        inner.display();
    }
}
