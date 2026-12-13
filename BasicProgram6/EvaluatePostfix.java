import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class EvaluatePostfix {
    public static int evaluate(String expression) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (char token : expression.toCharArray()) {
            if (Character.isWhitespace(token)) continue;
            if (Character.isDigit(token)) {
                stack.push(token - '0');
            } else {
                int right = stack.pop();
                int left = stack.pop();
                switch (token) {
                    case '+': stack.push(left + right); break;
                    case '-': stack.push(left - right); break;
                    case '*': stack.push(left * right); break;
                    case '/': stack.push(left / right); break;
                    default: throw new IllegalArgumentException("Unsupported operator: " + token);
                }
            }
        }
        return stack.pop();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(evaluate(input.nextLine()));
    }
}
