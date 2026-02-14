import java.util.HashMap;

public class HashTables  {
    public static void main(String[] args) {
        HashMap<String, Integer> marks = new HashMap<>();

        // Add key-value
        marks.put("Rakib", 85);
        marks.put("Arman", 90);

        // Get value
        System.out.println(marks.get("Rakib"));  // 85

        // Check key
        System.out.println(marks.containsKey("Arman"));  // true

        // Remove
        marks.remove("Rakib");

        // Iterate
        for (String name : marks.keySet()) {
            System.out.println(name + ": " + marks.get(name));
        }
    }
}
