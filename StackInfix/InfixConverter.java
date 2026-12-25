package StackInfix;

public class InfixConverter {

    private static int getPrecedence(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
            default:
                return 0;
        }
    }

    public static String toPostfix(String inputExpr) {
        CharStack stack = new CharStack();
        String postfixResult = "";
        int length = inputExpr.length();
        int i = 0;

        while (i < length) {
            char symbol = inputExpr.charAt(i);

            if (symbol == ' ') {
                i++;
                continue;
            }

            if (Character.isDigit(symbol)) {
                String numberBuffer = "";
                while (i < length && Character.isDigit(inputExpr.charAt(i))) {
                    numberBuffer = numberBuffer + inputExpr.charAt(i);
                    i++;
                }
                postfixResult = postfixResult + numberBuffer + " ";
                continue;
            } 
            else if (symbol == '(') {
                stack.push(String.valueOf(symbol));
            } 
            else if (symbol == ')') {
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    postfixResult = postfixResult + stack.pop() + " ";
                }
                stack.pop(); 
            } 
            else {
                while (!stack.isEmpty() && getPrecedence(stack.peek().charAt(0)) >= getPrecedence(symbol)) {
                    postfixResult = postfixResult + stack.pop() + " ";
                }
                stack.push(String.valueOf(symbol));
            }
            i++;
        }

        while (!stack.isEmpty()) {
            postfixResult = postfixResult + stack.pop() + " ";
        }

        return postfixResult.trim();
    }
}