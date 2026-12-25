import AdhimLibrary.graph.AdhimGraph;
import AdhimLibrary.linkedlist.AdhimLinkedList;
import AdhimLibrary.queue.AdhimQueue;
import AdhimLibrary.sorting.BubbleSort;
import AdhimLibrary.sorting.QuickSort;
import AdhimLibrary.stack.AdhimStack;
import AdhimLibrary.stack.InfixToPostfix;
import AdhimLibrary.tree.AdhimBST;
import AdhimLibrary.tree.AdhimBinaryTree;

/** Uji kasus tepi AdhimLibrary. Format keluaran: modul|skenario|hasil|status */
public class UjiKasusTepi {
    interface Aksi { Object jalankan(); }
    private static int gagal = 0;

    private static void uji(String modul, String skenario, String harapan, Aksi aksi) {
        String hasil;
        try {
            hasil = String.valueOf(aksi.jalankan());
        } catch (RuntimeException e) {
            hasil = e.getClass().getSimpleName();
        }
        boolean lulus = hasil.equals(harapan);
        if (!lulus) gagal++;
        System.out.println(modul + "|" + skenario + "|" + hasil + "|" + (lulus ? "Lulus" : "Gagal"));
    }

    public static void main(String[] args) {
        final AdhimLinkedList<String> list = new AdhimLinkedList<>();
        uji("Linked List", "removeFirst() pada list kosong", "IllegalStateException", () -> list.removeFirst());
        uji("Linked List", "addAt(-1, \"X\")", "IndexOutOfBoundsException", () -> { list.addAt(-1, "X"); return "ok"; });
        uji("Linked List", "get(5) pada list kosong", "IndexOutOfBoundsException", () -> list.get(5));
        uji("Linked List", "remove() data yang tidak ada", "false", () -> list.remove("Z"));
        uji("Stack", "peek() pada stack kosong", "IllegalStateException", () -> new AdhimStack<Integer>().peek());
        uji("Queue", "peek() pada queue kosong", "IllegalStateException", () -> new AdhimQueue<Integer>().peek());
        uji("Infix", "Ekspresi kosong", "IllegalArgumentException", () -> InfixToPostfix.convert(""));
        uji("Infix", "Kurung tidak ditutup: (A+B", "IllegalArgumentException", () -> InfixToPostfix.convert("(A+B"));
        uji("Infix", "Operator ganda: A+*B", "IllegalArgumentException", () -> InfixToPostfix.convert("A+*B"));
        uji("Sorting", "Array null", "aman", () -> { BubbleSort.sort((Integer[]) null); return "aman"; });
        uji("Sorting", "Array kosong", "0", () -> { int[] a = {}; QuickSort.sort(a); return a.length; });
        uji("Sorting", "100.000 data sudah terurut (QuickSort)", "terurut", () -> {
            int[] a = new int[100000];
            for (int i = 0; i < a.length; i++) a[i] = i;
            QuickSort.sort(a);
            for (int i = 1; i < a.length; i++) if (a[i - 1] > a[i]) return "acak";
            return "terurut";
        });
        uji("Binary Tree", "height() pohon kosong", "0", () -> new AdhimBinaryTree<Integer>().height());
        uji("BST", "findMin() pada BST kosong", "IllegalStateException", () -> new AdhimBST<Integer>().findMin());
        uji("BST", "insert(null)", "false", () -> new AdhimBST<Integer>().insert(null));
        uji("BST", "delete() data yang tidak ada", "false", () -> new AdhimBST<Integer>().delete(9));
        uji("Graph", "addEdge self-loop", "false", () -> new AdhimGraph<String>().addEdge("A", "A"));
        uji("Graph", "Dijkstra dengan bobot negatif", "IllegalStateException", () -> {
            AdhimGraph<String> g = new AdhimGraph<>();
            g.addEdge("A", "B", -1);
            return g.dijkstra("A");
        });
        uji("Graph", "Prim pada graf berarah", "IllegalStateException", () -> new AdhimGraph<String>(true).prim("A"));
        uji("Graph", "Kruskal pada graf kosong", "[] total=0", () -> new AdhimGraph<String>().kruskal());
        uji("Graph", "BFS dari vertex yang tidak ada", "[]", () -> new AdhimGraph<String>().bfs("X"));
        uji("Graph", "Jalur ke komponen terpisah", "tidak ada jalur", () -> {
            AdhimGraph<String> g = new AdhimGraph<>();
            g.addEdge("A", "B");
            g.addEdge("C", "D");
            return g.shortestPath("A", "D");
        });
        System.out.println("Gagal: " + gagal);
        if (gagal > 0) System.exit(1);
    }
}
