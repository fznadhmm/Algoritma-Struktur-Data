import AdhimLibrary.stack.AdhimStack;
import AdhimLibrary.stack.InfixToPostfix;

public class MainStack {
    public static void main(String[] args) {
        AdhimStack<Integer> stack = new AdhimStack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Isi stack     : " + stack);
        System.out.println("Size          : " + stack.size());
        System.out.println("Peek          : " + stack.peek());
        System.out.println("search(10)    : posisi " + stack.search(10) + " dari atas");
        System.out.println("contains(99)  : " + stack.contains(99));

        System.out.println("Pop           : " + stack.pop());
        System.out.println("Pop           : " + stack.pop());
        System.out.println("Sisa          : " + stack);

        stack.clear();
        System.out.println("Setelah clear : size=" + stack.size() + " empty=" + stack.isEmpty());

        stack.push(77);
        System.out.println("Pakai ulang   : " + stack);
        stack.pop();

        try {
            stack.pop();
        } catch (IllegalStateException e) {
            System.out.println("Exception     : " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== Konversi Infix ke Postfix ===");
        String[] ekspresi = {
            "A + B * C",
            "(A + B) * (C - D)",
            "2 ^ 3 ^ 2",
            "12 + 3 * (4 - 1)"
        };
        for (int i = 0; i < ekspresi.length; i++) {
            System.out.println(ekspresi[i] + "  =>  " + InfixToPostfix.convert(ekspresi[i]));
        }

        try {
            InfixToPostfix.convert("(A + B");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid expr  : " + e.getMessage());
        }
    }
}
