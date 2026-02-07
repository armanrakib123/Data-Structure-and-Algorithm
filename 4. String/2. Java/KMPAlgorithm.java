public class KMPAlgorithm {
    void KMPSearch(String pat, String txt) {
        int M = pat.length();
        int N = txt.length();

        // ১. LPS অ্যারে তৈরি করা
        int[] lps = new int[M];
        computeLPSArray(pat, M, lps);

        int i = 0; // index for txt[]
        int j = 0; // index for pat[]
        while (i < N) {
            if (pat.charAt(j) == txt.charAt(i)) {
                i++;
                j++;
            }
            if (j == M) {
                System.out.println("Pattern পাওয়া গেছে index: " + (i - j));
                j = lps[j - 1]; // পরের ম্যাচ খোঁজার জন্য
            }
            // Mismatch হলে
            else if (i < N && pat.charAt(j) != txt.charAt(i)) {
                if (j != 0)
                    j = lps[j - 1]; // এটাই সেই 'স্কিপ' করার ম্যাজিক
                else
                    i = i + 1;
            }
        }
    }

    // LPS অ্যারে ক্যালকুলেট করার মেথড
    void computeLPSArray(String pat, int M, int[] lps) {
        int len = 0;
        int i = 1;
        lps[0] = 0;

        while (i < M) {
            if (pat.charAt(i) == pat.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
    }

    public static void main(String args[]) {
        String txt = "ABABDABACDABABCABAB";
        String pat = "ABABCABAB";
        new KMPAlgorithm().KMPSearch(pat, txt);
    }
}