public class RabinKarp {
    // d হলো ক্যারেক্টার সেটের সংখ্যা (যেমন ASCII এর জন্য ২৫৬)
    public final static int d = 256;

    static void search(String pat, String txt, int q) {
        int M = pat.length();
        int N = txt.length();
        int i, j;
        int p = 0; // প্যাটার্নের হ্যাশ ভ্যালু
        int t = 0; // টেক্সটের উইন্ডোর হ্যাশ ভ্যালু
        int h = 1;

        // h = pow(d, M-1) % q
        for (i = 0; i < M - 1; i++)
            h = (h * d) % q;

        // প্যাটার্ন এবং প্রথম উইন্ডোর প্রাথমিক হ্যাশ বের করা
        for (i = 0; i < M; i++) {
            p = (d * p + pat.charAt(i)) % q;
            t = (d * t + txt.charAt(i)) % q;
        }

        // টেক্সটের ওপর দিয়ে উইন্ডো স্লাইড করা
        for (i = 0; i <= N - M; i++) {
            // যদি হ্যাশ ভ্যালু মিলে যায়
            if (p == t) {
                // ক্যারেক্টার বাই ক্যারেক্টার চেক (Collision এড়াতে)
                for (j = 0; j < M; j++) {
                    if (txt.charAt(i + j) != pat.charAt(j))
                        break;
                }
                if (j == M)
                    System.out.println("Pattern পাওয়া গেছে ইনডেক্স: " + i);
            }

            // পরের উইন্ডোর হ্যাশ ক্যালকুলেট করা (Rolling Hash)
            if (i < N - M) {
                t = (d * (t - txt.charAt(i) * h) + txt.charAt(i + M)) % q;

                // যদি t নেগেটিভ হয়ে যায়, তবে পজিটিভ করা
                if (t < 0) t = (t + q);
            }
        }
    }

    public static void main(String[] args) {
        String txt = "GEEKS FOR GEEKS";
        String pat = "GEEK";
        int q = 101; // একটি প্রাইম নাম্বার
        search(pat, txt, q);
    }
}