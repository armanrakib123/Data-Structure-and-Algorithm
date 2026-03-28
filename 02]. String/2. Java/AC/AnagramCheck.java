import java.util.Arrays;

public class AnagramCheck {
    public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "silent";

        // ছোট হাতের অক্ষরে convert
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        // char array তে convert
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();

        // sort
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        if(Arrays.equals(arr1, arr2)) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not Anagram");
        }
    }
}