import java.util.HashMap;

public class FrequencyCount {
    public static void main(String[] args) {
        int[] arr = {2, 3, 2, 5, 3, 2};

        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }


        for (int key : freq.keySet()) {
            System.out.println(key + " → " + freq.get(key) + " বার");
        }
    }
}