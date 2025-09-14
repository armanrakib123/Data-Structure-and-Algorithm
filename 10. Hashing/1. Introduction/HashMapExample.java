import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
    public static void main(String[] args) {
        // একটি HashMap তৈরি করা হলো, যেখানে Key হবে String এবং Value হবে Integer
        Map<String, Integer> studentScores = new HashMap<>();

        // 1. ডেটা যোগ করা (put)
        studentScores.put("Alice", 95);
        studentScores.put("Bob", 88);
        studentScores.put("Charlie", 92);

        // "Bob"-এর স্কোর আবার যোগ করলে আগের ভ্যালুটি আপডেট হয়ে যাবে
        studentScores.put("Bob", 90);

        System.out.println("Student Scores: " + studentScores);

        // 2. ডেটা খুঁজে বের করা (get)
        int aliceScore = studentScores.get("Alice");
        System.out.println("Alice's score: " + aliceScore); // আউটপুট: 95

        // 3. ডেটা ডিলিট করা (remove)
        studentScores.remove("Charlie");
        System.out.println("After removing Charlie: " + studentScores);

        // 4. Key আছে কি না তা পরীক্ষা করা (containsKey)
        boolean hasBob = studentScores.containsKey("Bob");
        System.out.println("Does the map contain Bob? " + hasBob); // আউটপুট: true
    }
}