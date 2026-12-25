import AdhimLibrary.tree.AdhimBST;
import AdhimLibrary.tree.AdhimBinaryTree;

public class MainTree {
    public static void main(String[] args) {
        System.out.println("=== AdhimBinaryTree (Level-Order) ===");
        AdhimBinaryTree<Integer> tree = new AdhimBinaryTree<>();
        for (int i = 1; i <= 7; i++) {
            tree.insert(i);
        }

        System.out.println("Inorder       : " + tree.inorder());
        System.out.println("Preorder      : " + tree.preorder());
        System.out.println("Postorder     : " + tree.postorder());
        System.out.println("LevelOrder    : " + tree.levelOrder());
        System.out.println("Size / Height : " + tree.size() + " / " + tree.height());
        System.out.println("Leaves        : " + tree.countLeaves());
        System.out.println("contains(5)   : " + tree.contains(5));
        System.out.println("contains(99)  : " + tree.contains(99));

        tree.clear();
        System.out.println("Setelah clear : size=" + tree.size() + " empty=" + tree.isEmpty());

        System.out.println();
        System.out.println("=== AdhimBST (Binary Search Tree) ===");
        AdhimBST<Integer> bst = new AdhimBST<>();
        int[] nilai = {50, 30, 70, 20, 40, 60, 80, 30};
        for (int i = 0; i < nilai.length; i++) {
            bst.insert(nilai[i]);
        }

        System.out.println("Inorder (urut): " + bst.inorder());
        System.out.println("Preorder      : " + bst.preorder());
        System.out.println("LevelOrder    : " + bst.levelOrder());
        System.out.println("Size          : " + bst.size() + " (duplikat 30 diabaikan)");
        System.out.println("Min / Max     : " + bst.findMin() + " / " + bst.findMax());
        System.out.println("Height/Leaves : " + bst.height() + " / " + bst.countLeaves());
        System.out.println("contains(40)  : " + bst.contains(40));

        bst.delete(30);
        System.out.println("Hapus 30      : " + bst.inorder() + " size=" + bst.size());
        bst.delete(80);
        System.out.println("Hapus 80      : " + bst.inorder() + " size=" + bst.size());

        AdhimBST<String> nama = new AdhimBST<>();
        nama.insert("Citra");
        nama.insert("Andi");
        nama.insert("Budi");
        nama.insert("Dedi");
        System.out.println("BST String    : " + nama);
    }
}
