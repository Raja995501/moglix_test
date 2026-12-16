import java.util.Stack;

public class Moglix_test {
    public static String longestValidParentheses(String s) {

        Stack<Integer> stack = new Stack<>();
        stack.push(-1);

        int maxLength = 0;
        int start = -1;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();

                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    int length = i - stack.peek();

                    if (length > maxLength) {
                        maxLength = length;
                        start = stack.peek() + 1;
                    }
                }
            }
        }

        if (maxLength == 0) {
            return "0";
        }

        return s.substring(start, start + maxLength);
    }

    static void main() {

        String s1 = ")()())";
        String s2 = "(()";
        String s3 = "";

        System.out.println("Output of Input 1 -> " + longestValidParentheses(s1));
        System.out.println("Output of Input 2  -> " + longestValidParentheses(s2));
        System.out.println("Output of Input 3  -> " + longestValidParentheses(s3));

    }
}
