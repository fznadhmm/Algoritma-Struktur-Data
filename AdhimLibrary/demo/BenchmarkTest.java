import AdhimLibrary.graph.AdhimGraph;
import AdhimLibrary.linkedlist.AdhimLinkedList;
import AdhimLibrary.queue.AdhimQueue;
import AdhimLibrary.sorting.BubbleSort;
import AdhimLibrary.sorting.InsertionSort;
import AdhimLibrary.sorting.MergeSort;
import AdhimLibrary.sorting.QuickSort;
import AdhimLibrary.sorting.SelectionSort;
import AdhimLibrary.sorting.ShellSort;
import AdhimLibrary.stack.AdhimStack;
import AdhimLibrary.stack.InfixToPostfix;
import AdhimLibrary.tree.AdhimBST;
import AdhimLibrary.tree.AdhimBinaryTree;

/**
 * Pengujian otomatis sederhana (tanpa JUnit) dan benchmark waktu eksekusi
 * untuk seluruh algoritma sorting di AdhimLibrary.
 */
public class BenchmarkTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("=== Pengujian Fungsional AdhimLibrary ===");
        testList();
        testStackAndInfix();
        testQueue();
        testSorting();
        testTrees();
        testGraph();

        System.out.println("Total: " + passed + " PASS, " + failed + " FAIL");
        if (failed > 0) {
            System.exit(1);
        }

        System.out.println();
        System.out.println("=== Benchmark Sorting (ms, array acak) ===");
        int[] sizes = {1000, 5000, 10000};
        System.out.println("Ukuran | Bubble  | Selection | Insertion | Shell  | Merge  | Quick");
        for (int s = 0; s < sizes.length; s++) {
            int n = sizes[s];
            int[] base = generateRandom(n, 42L + n);
            double tBubble = benchBubble(base);
            double tSelection = benchSelection(base);
            double tInsertion = benchInsertion(base);
            double tShell = benchShell(base);
            double tMerge = benchMerge(base);
            double tQuick = benchQuick(base);
            System.out.println(
                pad(String.valueOf(n), 6) + " | "
                + pad(fmt(tBubble), 7) + " | "
                + pad(fmt(tSelection), 9) + " | "
                + pad(fmt(tInsertion), 9) + " | "
                + pad(fmt(tShell), 6) + " | "
                + pad(fmt(tMerge), 6) + " | "
                + fmt(tQuick)
            );
        }
    }

    private static void testList() {
        AdhimLinkedList<String> list = new AdhimLinkedList<>();
        check("List awal kosong", list.isEmpty() && list.size() == 0);
        list.add("B");
        list.addFirst("A");
        list.addLast("D");
        list.addAt(2, "C");
        check("List insert & order", "[A, B, C, D]".equals(list.toString()));
        check("List reverse string", "[D, C, B, A]".equals(list.toReverseString()));
        list.reverse();
        check("List reverse in-place", "[D, C, B, A]".equals(list.toString()));
        check("List remove nilai", list.remove("B") && !list.remove("Z"));
        check("List removeFirst & Last", "D".equals(list.removeFirst()) && "A".equals(list.removeLast()));
        list.clear();
        check("List clear & reuse", list.isEmpty());
        list.add("X");
        check("List setelah clear", "[X]".equals(list.toString()) && list.size() == 1);
    }

    private static void testStackAndInfix() {
        AdhimStack<Integer> st = new AdhimStack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        check("Stack LIFO pop", st.pop() == 3 && st.peek() == 2 && st.search(1) == 2);
        st.clear();
        boolean threw = false;
        try {
            st.pop();
        } catch (IllegalStateException e) {
            threw = true;
        }
        check("Stack kosong lempar IllegalStateException", threw);
        check("Infix -> Postfix dasar", "A B C * +".equals(InfixToPostfix.convert("A + B * C")));
        check("Infix -> Postfix kurung", "A B + C D - *".equals(InfixToPostfix.convert("(A + B) * (C - D)")));
        check("Infix -> Postfix pangkat right-assoc", "2 3 2 ^ ^".equals(InfixToPostfix.convert("2 ^ 3 ^ 2")));
    }

    private static void testQueue() {
        AdhimQueue<String> q = new AdhimQueue<>();
        q.enqueue("satu");
        q.enqueue("dua");
        q.enqueue("tiga");
        check("Queue FIFO", "satu".equals(q.dequeue()) && "dua".equals(q.peek()) && "tiga".equals(q.peekRear()));
        q.dequeue();
        q.dequeue();
        check("Queue kosong setelah dequeue habis", q.isEmpty() && q.size() == 0);
        boolean threw = false;
        try {
            q.dequeue();
        } catch (IllegalStateException e) {
            threw = true;
        }
        check("Queue kosong lempar IllegalStateException", threw);
    }

    private static void testSorting() {
        int[] base = generateRandom(200, 12345L);
        int[] b = cloneInt(base); BubbleSort.sort(b);
        int[] s = cloneInt(base); SelectionSort.sort(s);
        int[] ins = cloneInt(base); InsertionSort.sort(ins);
        int[] sh = cloneInt(base); ShellSort.sort(sh);
        int[] m = cloneInt(base); MergeSort.sort(m);
        int[] q = cloneInt(base); QuickSort.sort(q);
        check("Sorting 6 algoritma terurut", isSorted(b) && isSorted(s) && isSorted(ins)
                && isSorted(sh) && isSorted(m) && isSorted(q));
        check("Sorting 6 algoritma hasil sama", sameArray(b, s) && sameArray(s, ins)
                && sameArray(ins, sh) && sameArray(sh, m) && sameArray(m, q));

        String[] words = {"jeruk", "apel", "pisang", "mangga"};
        QuickSort.sort(words, false);
        check("Sorting generik descending", "pisang".equals(words[0]) && "apel".equals(words[3]));
    }

    private static void testTrees() {
        AdhimBinaryTree<Integer> bt = new AdhimBinaryTree<>();
        for (int i = 1; i <= 7; i++) bt.insert(i);
        check("BinaryTree level-order & height", "[1, 2, 3, 4, 5, 6, 7]".equals(bt.levelOrder())
                && bt.height() == 3 && bt.countLeaves() == 4);

        AdhimBST<Integer> bst = new AdhimBST<>();
        int[] vals = {50, 30, 70, 20, 40, 60, 80, 30};
        for (int i = 0; i < vals.length; i++) bst.insert(vals[i]);
        check("BST abaikan duplikat & terurut", bst.size() == 7
                && "[20, 30, 40, 50, 60, 70, 80]".equals(bst.inorder()));
        bst.delete(30);
        check("BST hapus node 2 anak", bst.size() == 6
                && "[20, 40, 50, 60, 70, 80]".equals(bst.inorder()));
    }

    private static void testGraph() {
        AdhimGraph<String> g = new AdhimGraph<>();
        g.addEdge("A", "B", 2);
        g.addEdge("A", "C", 3);
        g.addEdge("B", "C", 1);
        g.addEdge("B", "D", 4);
        g.addEdge("C", "D", 5);
        check("Graph tolak self-loop & duplikat", !g.addEdge("A", "A", 1) && !g.addEdge("B", "A", 9));
        check("Graph Dijkstra & shortestPath", "A -> B -> D (cost 6)".equals(g.shortestPath("A", "D")));
        check("Graph Prim & Kruskal total sama", g.prim("A").endsWith("total=7") && g.kruskal().endsWith("total=7"));
        g.removeVertex("D");
        check("Graph removeVertex update count", g.vertexCount() == 3 && g.edgeCount() == 3);

        AdhimGraph<String> dg = new AdhimGraph<>(true);
        dg.addEdge("S", "A", 4);
        dg.addEdge("S", "B", 1);
        dg.addEdge("B", "A", 2);
        dg.addEdge("A", "T", 1);
        check("Digraph jalur terpendek & arah", "S -> B -> A -> T (cost 4)".equals(dg.shortestPath("S", "T"))
                && "tidak ada jalur".equals(dg.shortestPath("T", "S")));
    }

    private static void check(String name, boolean ok) {
        if (ok) {
            passed++;
            System.out.println("  [PASS] " + name);
        } else {
            failed++;
            System.out.println("  [FAIL] " + name);
        }
    }

    // LCG sederhana agar tanpa java.util.Random
    private static int[] generateRandom(int n, long seed) {
        int[] arr = new int[n];
        long state = seed;
        for (int i = 0; i < n; i++) {
            state = (state * 6364136223846793005L + 1442695040888963407L);
            arr[i] = (int) ((state >>> 33) % 100000);
        }
        return arr;
    }

    private static int[] cloneInt(int[] src) {
        int[] dst = new int[src.length];
        for (int i = 0; i < src.length; i++) dst[i] = src[i];
        return dst;
    }

    private static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) return false;
        }
        return true;
    }

    private static boolean sameArray(int[] a, int[] b) {
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) return false;
        }
        return true;
    }

    private static double benchBubble(int[] base) {
        int[] copy = cloneInt(base);
        long t0 = System.nanoTime();
        BubbleSort.sort(copy);
        return (System.nanoTime() - t0) / 1_000_000.0;
    }

    private static double benchSelection(int[] base) {
        int[] copy = cloneInt(base);
        long t0 = System.nanoTime();
        SelectionSort.sort(copy);
        return (System.nanoTime() - t0) / 1_000_000.0;
    }

    private static double benchInsertion(int[] base) {
        int[] copy = cloneInt(base);
        long t0 = System.nanoTime();
        InsertionSort.sort(copy);
        return (System.nanoTime() - t0) / 1_000_000.0;
    }

    private static double benchShell(int[] base) {
        int[] copy = cloneInt(base);
        long t0 = System.nanoTime();
        ShellSort.sort(copy);
        return (System.nanoTime() - t0) / 1_000_000.0;
    }

    private static double benchMerge(int[] base) {
        int[] copy = cloneInt(base);
        long t0 = System.nanoTime();
        MergeSort.sort(copy);
        return (System.nanoTime() - t0) / 1_000_000.0;
    }

    private static double benchQuick(int[] base) {
        int[] copy = cloneInt(base);
        long t0 = System.nanoTime();
        QuickSort.sort(copy);
        return (System.nanoTime() - t0) / 1_000_000.0;
    }

    private static String fmt(double ms) {
        long hundredths = (long) (ms * 100.0 + 0.5);
        long whole = hundredths / 100;
        long frac = hundredths % 100;
        return whole + "." + (frac < 10 ? "0" : "") + frac;
    }

    private static String pad(String s, int width) {
        StringBuilder sb = new StringBuilder(s);
        while (sb.length() < width) sb.append(' ');
        return sb.toString();
    }
}
