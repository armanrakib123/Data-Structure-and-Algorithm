import java.util.Arrays;
import java.util.Stack;

public class FindPermutation {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(findPermutation("DDIIDI")));
    }

    public static int[] findPermutation(String s) {
        Stack<Integer> stack = new Stack<>();
        int[] op = new int[s.length() + 1];
        int idx = 0;
        for (int i = 0; i < s.length(); i++) {
            char cur = s.charAt(i);
            if (cur == 'D') {
                stack.add(i + 1);
            } else {
                op[idx++] = i + 1;
                while (!stack.isEmpty()) op[idx++] = stack.pop();
            }
        }
        stack.add(s.length() + 1);
        while (!stack.isEmpty()) op[idx++] = stack.pop();
        return op;
    }
}
