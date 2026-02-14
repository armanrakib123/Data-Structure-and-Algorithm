import java.util.HashMap;

public class FrequencyCounter {
    public static void main(String[] args) {
        String str = "hello java";
        HashMap<Character, Integer> countMap = new HashMap<>();

        // String-কে char array-তে রূপান্তর করে লুপ চালানো
        for (char c : str.toCharArray()) {
            if (c == ' ') continue; // স্পেস বাদ দেওয়ার জন্য

            if (countMap.containsKey(c)) {
                countMap.put(c, countMap.get(c) + 1);
            } else {
                countMap.put(c, 1);
            }
        }

        System.out.println("অক্ষরের ফ্রিকোয়েন্সি: " + countMap);
    }
}