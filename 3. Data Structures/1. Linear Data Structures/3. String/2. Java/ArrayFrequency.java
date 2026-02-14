public class ArrayFrequency {
    public static void main(String[] args) {
        String input = "apple";
        int[] freq = new int[256]; // ASCII ক্যারেক্টারের জন্য

        for (int i = 0; i < input.length(); i++) {
            freq[input.charAt(i)]++;
        }

        // ফলাফল প্রিন্ট করা
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                System.out.println((char) i + " : " + freq[i]);
            }
        }
    }
}