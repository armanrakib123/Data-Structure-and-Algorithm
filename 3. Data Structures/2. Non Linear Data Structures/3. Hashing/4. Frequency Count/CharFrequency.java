import java.util.HashMap;

public class CharFrequency {
    public static void main(String[] args) {
        String str = "banana";
        HashMap<Character, Integer> freq = new HashMap<>();

        for (char ch : str.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        for (char key : freq.keySet()) {
            System.out.println(key + " → " + freq.get(key) + " বার");
        }
    }
}