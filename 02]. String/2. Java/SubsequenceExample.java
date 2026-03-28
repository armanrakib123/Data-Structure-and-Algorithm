public class SubsequenceExample {
    public static void findSubsequences(String str, String current, int index) {
        if (index == str.length()) {
            System.out.println(current);
            return;
        }
        // ১. ক্যারেক্টারটি গ্রহণ করে (Pick)
        findSubsequences(str, current + str.charAt(index), index + 1);
        // ২. ক্যারেক্টারটি গ্রহণ না করে (Don't Pick)
        findSubsequences(str, current, index + 1);
    }

    public static void main(String[] args) {
        findSubsequences("abc", "", 0);
    }
}