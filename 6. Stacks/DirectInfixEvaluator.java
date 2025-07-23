import java.util.Stack;
public class DirectInfixEvaluator {

    public static int applyOperator(int a, int b, char op) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': return a / b;
        }
        return 0;
    }

    public static int precedence(char op) {
        switch (op) {
            case '+':
            case '-': return 1;
            case '*':
            case '/': return 2;
        }
        return 0;
    }

    public static int evaluate(String expr) {
        Stack<Integer> numbers = new Stack<>();
        Stack<Character> operators = new Stack<>();

        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);

            // Skip spaces
            if (ch == ' ') continue;

            // If digit
            if (Character.isDigit(ch)) {
                numbers.push(ch - '0');
            }
            // If opening bracket
            else if (ch == '(') {
                operators.push(ch);
            }
            // If closing bracket
            else if (ch == ')') {
                while (operators.peek() != '(') {
                    int b = numbers.pop();
                    int a = numbers.pop();
                    char op = operators.pop();
                    numbers.push(applyOperator(a, b, op));
                }
                operators.pop(); // Remove '('
            }
            // If operator
            else {
                while (!operators.isEmpty() && precedence(ch) <= precedence(operators.peek())) {
                    if (operators.peek() == '(') break;
                    int b = numbers.pop();
                    int a = numbers.pop();
                    char op = operators.pop();
                    numbers.push(applyOperator(a, b, op));
                }
                operators.push(ch);
            }
        }

        // Remaining operations
        while (!operators.isEmpty()) {
            int b = numbers.pop();
            int a = numbers.pop();
            char op = operators.pop();
            numbers.push(applyOperator(a, b, op));
        }

        return numbers.pop();
    }

    public static void main(String[] args) {
        String expr = "((2*3)+(5*4))-9";
        int result = evaluate(expr);
        System.out.println("Result: " + result);  // Output: 17
    }
}