public class LocalInnerExample {

    void show() {

        class LocalInner {
            void display() {
                System.out.println("Inside Local Inner Class");
            }
        }

        LocalInner local = new LocalInner();
        local.display();
    }

    public static void main(String[] args) {
        LocalInnerExample obj = new LocalInnerExample();
        obj.show();
    }
}
