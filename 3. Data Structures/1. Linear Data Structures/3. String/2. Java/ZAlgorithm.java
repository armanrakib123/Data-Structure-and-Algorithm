public class ZAlgorithm {

    // Z-Array তৈরি করার মেথড
    private static int[] calculateZ(String s) {
        int n = s.length();
        int[] z = new int[n];
        int L = 0, R = 0;

        for (int i = 1; i < n; i++) {
            if (i <= R) {
                z[i] = Math.min(R - i + 1, z[i - L]);
            }
            while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) {
                z[i]++;
            }
            if (i + z[i] - 1 > R) {
                L = i;
                R = i + z[i] - 1;
            }
        }
        return z;
    }

    public static void search(String text, String pattern) {
        // স্পেশাল ফরম্যাট: প্যাটার্ন + $ + টেক্সট
        String concat = pattern + "$" + text;
        int patLen = pattern.length();
        int[] z = calculateZ(concat);

        System.out.print("Pattern পাওয়া গেছে ইন্ডেক্সগুলোতে: ");
        for (int i = 0; i < z.length; i++) {
            // যদি Z-মান প্যাটার্ন লেন্থের সমান হয়
            if (z[i] == patLen) {
                // আমরা মেইন টেক্সটের ইন্ডেক্স বের করছি
                System.out.print((i - patLen - 1) + " ");
            }
        }
    }

    public static void main(String[] args) {
        String text = "baabaa";
        String pattern = "aab";
        search(text, pattern);
    }
}