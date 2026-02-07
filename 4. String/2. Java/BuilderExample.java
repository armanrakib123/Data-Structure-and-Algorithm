public class BuilderExample {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Rocket");

        sb.append(" ship");      // "Rocket ship"
        sb.insert(0, "Big ");    // "Big Rocket ship"
        sb.reverse();            // "pihs tekcoR giB"

        System.out.println(sb.toString());
    }
}