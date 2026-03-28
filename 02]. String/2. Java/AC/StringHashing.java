public class StringHashing{
    static final int P = 31;
    static final int M = (int)1e9 + 9;

    public static long computeHash(String s) {
        long hash = 0;
        long power = 1;
        for (char c : s.toCharArray()) {
            hash = (hash + (c - 'a' + 1) * power) % M;
            power = (power * P) % M;
        }
        return hash;
    }

    public static void main(String[] args) {
        String s = "Rakib";
        System.out.println("Hash of " + s + " = " + computeHash(s));
    }
}
