import java.util.Stack;

public class BalancedParentheses {

    public static boolean isBalanced(String expr) {
        Stack<Character> stack = new Stack<>();

        for (char ch : expr.toCharArray()) {

            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }

            else if (ch == ')' || ch == '}' || ch == ']') {

                char top = stack.pop();


                if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }


        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String s1 = "({[()]})";
        String s2 = "{[(])}";

        System.out.println("s1: " + isBalanced(s1));
        System.out.println("s2: " + isBalanced(s2));
    }
}
