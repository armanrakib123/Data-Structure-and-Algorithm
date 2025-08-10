import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();

        // Insert
        map.put("apple", 5);
        map.put("banana", 3);

        // Search
        System.out.println(map.get("apple"));  // Output: 5

        // Delete
        map.remove("banana");

        // Check existence
        System.out.println(map.containsKey("apple"));  // true
    }
}