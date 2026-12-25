package AdhimLibrary.stack;

/**
 * Konversi ekspresi aritmatika infix ke postfix menggunakan AdhimStack.
 * Mendukung huruf, angka multi-digit, underscore, titik desimal, tanda kurung,
 * dan operator +, -, *, /, %, ^ (pangkat bersifat right-associative).
 */
public class InfixToPostfix {

    private InfixToPostfix() {
        // Kelas utilitas, tidak perlu diinstansiasi
    }

    /** Mengubah ekspresi infix menjadi postfix dengan spasi antar token. */
    public static String convert(String infix) {
        if (infix == null || infix.trim().isEmpty()) {
            throw new IllegalArgumentException("Ekspresi infix tidak boleh kosong");
        }

        AdhimStack<Character> operators = new AdhimStack<>();
        StringBuilder result = new StringBuilder();
        boolean expectOperand = true;

        int i = 0;
        while (i < infix.length()) {
            char ch = infix.charAt(i);

            if (isSpace(ch)) {
                i++;
                continue;
            }

            if (isOperandChar(ch)) {
                if (!expectOperand) {
                    throw new IllegalArgumentException("Operator hilang sebelum operand di indeks " + i);
                }
                int start = i;
                while (i < infix.length() && isOperandChar(infix.charAt(i))) {
                    i++;
                }
                appendToken(result, infix.substring(start, i));
                expectOperand = false;
                continue;
            }

            if (ch == '(') {
                if (!expectOperand) {
                    throw new IllegalArgumentException("Operator hilang sebelum '(' di indeks " + i);
                }
                operators.push(ch);
                i++;
                continue;
            }

            if (ch == ')') {
                if (expectOperand) {
                    throw new IllegalArgumentException("Ekspresi tidak valid sebelum ')' di indeks " + i);
                }
                boolean foundOpen = false;
                while (!operators.isEmpty()) {
                    char topOp = operators.pop();
                    if (topOp == '(') {
                        foundOpen = true;
                        break;
                    }
                    appendToken(result, String.valueOf(topOp));
                }
                if (!foundOpen) {
                    throw new IllegalArgumentException("Tanda kurung ')' tidak memiliki pasangan");
                }
                i++;
                continue;
            }

            if (isOperator(ch)) {
                if (expectOperand) {
                    throw new IllegalArgumentException("Operand hilang sebelum operator '" + ch + "' di indeks " + i);
                }
                while (!operators.isEmpty() && operators.peek() != '(') {
                    char topOp = operators.peek();
                    int topPrec = precedence(topOp);
                    int curPrec = precedence(ch);
                    boolean shouldPop = (ch == '^') ? (topPrec > curPrec) : (topPrec >= curPrec);
                    if (shouldPop) {
                        appendToken(result, String.valueOf(operators.pop()));
                    } else {
                        break;
                    }
                }
                operators.push(ch);
                expectOperand = true;
                i++;
                continue;
            }

            throw new IllegalArgumentException("Karakter tidak dikenali: '" + ch + "' di indeks " + i);
        }

        if (expectOperand) {
            throw new IllegalArgumentException("Ekspresi berakhir tidak lengkap");
        }

        while (!operators.isEmpty()) {
            char topOp = operators.pop();
            if (topOp == '(') {
                throw new IllegalArgumentException("Tanda kurung '(' tidak ditutup");
            }
            appendToken(result, String.valueOf(topOp));
        }

        return result.toString();
    }

    private static boolean isSpace(char ch) {
        return ch == ' ' || ch == '\t' || ch == '\n' || ch == '\r';
    }

    private static boolean isOperandChar(char ch) {
        return (ch >= 'a' && ch <= 'z')
                || (ch >= 'A' && ch <= 'Z')
                || (ch >= '0' && ch <= '9')
                || ch == '_'
                || ch == '.';
    }

    private static boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '%' || ch == '^';
    }

    private static int precedence(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
            case '%':
                return 2;
            case '^':
                return 3;
            default:
                return 0;
        }
    }

    private static void appendToken(StringBuilder sb, String token) {
        if (sb.length() > 0) {
            sb.append(' ');
        }
        sb.append(token);
    }
}
