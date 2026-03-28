public class StringHashing {
    public static long computeHash(String s) {
        int p = 31; // বেস (প্রাইম নাম্বার)
        int m = 1_000_000_009; // মোডুলাস (বড় প্রাইম নাম্বার)
        long hashValue = 0;
        long p_pow = 1;

        for (char c : s.toCharArray()) {
            // প্রতিটি ক্যারেক্টারকে একটি মান দেওয়া (a=1, b=2, ...)
            int val = c - 'a' + 1;
            hashValue = (hashValue + val * p_pow) % m;
            p_pow = (p_pow * p) % m;
        }
        return hashValue;
    }

    public static void main(String[] args) {
        String s1 = "apple";
        String s2 = "apple";
        String s3 = "apply";

        System.out.println("Hash of s1: " + computeHash(s1));
        System.out.println("Hash of s2: " + computeHash(s2));
        System.out.println("Hash of s3: " + computeHash(s3));
    }
}