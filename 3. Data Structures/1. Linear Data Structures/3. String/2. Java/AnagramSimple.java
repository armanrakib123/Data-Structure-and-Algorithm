import java.util.Arrays;

public class AnagramSimple {
    public static void main(String[] args) {
        String s1 = "listen";
        String s2 = "silent";

        if (isAnagram(s1, s2)) {
            System.out.println("অ্যানাগ্রাম!");
        } else {
            System.out.println("অ্যানাগ্রাম নয়।");
        }
    }

    public static boolean isAnagram(String str1, String str2) {
        if (str1.length() != str2.length()) return false;

        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();

        // সর্ট বা সাজানো হচ্ছে
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // সাজানোর পর মিলে গেলে অ্যানাগ্রাম
        return Arrays.equals(arr1, arr2);
    }
}