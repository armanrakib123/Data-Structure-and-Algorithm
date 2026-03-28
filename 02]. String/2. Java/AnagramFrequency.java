public class AnagramFrequency {
    public static boolean checkAnagram(String a, String b) {
        if (a.length() != b.length()) return false;

        int[] charCounts = new int[256]; // ASCII এর জন্য

        for (int i = 0; i < a.length(); i++) {
            charCounts[a.charAt(i)]++; // প্রথম স্ট্রিংয়ের জন্য যোগ
            charCounts[b.charAt(i)]--; // দ্বিতীয় স্ট্রিংয়ের জন্য বিয়োগ
        }

        // যদি সব কাউন্ট ০ হয়, তবেই অ্যানাগ্রাম
        for (int count : charCounts) {
            if (count != 0) return false;
        }
        return true;
    }
}