import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class BalancedParentheses {
    public static boolean isBalanced(String expression) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char ch : expression.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) return false;
                char opening = stack.pop();
                if ((ch == ')' && opening != '(') ||
                    (ch == '}' && opening != '{') ||
                    (ch == ']' && opening != '[')) return false;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(isBalanced(input.nextLine()) ? "Balanced" : "Not Balanced");
    }
}
