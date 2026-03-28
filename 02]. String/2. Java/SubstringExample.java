public class SubstringExample {
    public static void main(String[] args) {
        String str = "abc";
        // দুটি লুপ ব্যবহার করে সাব-স্ট্রিং বের করা যায়
        for (int i = 0; i < str.length(); i++) {
            for (int j = i + 1; j <= str.length(); j++) {
                System.out.println(str.substring(i, j));
            }
        }
    }
}