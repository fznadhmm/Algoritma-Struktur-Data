package AdhimLibrary.tree;

import AdhimLibrary.queue.AdhimQueue;

/**
 * Implementasi Binary Tree generik dengan penyisipan level-order.
 * Tidak membutuhkan aturan urutan (Comparable).
 *
 * @param <T> tipe data elemen pada setiap node
 */
public class AdhimBinaryTree<T> {

    private static class Node<T> {
        T data;
        Node<T> left;
        Node<T> right;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> root;
    private int size;

    public AdhimBinaryTree() {
        this.root = null;
        this.size = 0;
    }

    public void insert(T data) {
        Node<T> newNode = new Node<>(data);
        if (root == null) {
            root = newNode;
            size++;
            return;
        }

        AdhimQueue<Node<T>> queue = new AdhimQueue<>();
        queue.enqueue(root);

        while (!queue.isEmpty()) {
            Node<T> current = queue.dequeue();

            if (current.left == null) {
                current.left = newNode;
                size++;
                return;
            }
            queue.enqueue(current.left);

            if (current.right == null) {
                current.right = newNode;
                size++;
                return;
            }
            queue.enqueue(current.right);
        }
    }

    public boolean contains(T data) {
        if (root == null) {
            return false;
        }

        AdhimQueue<Node<T>> queue = new AdhimQueue<>();
        queue.enqueue(root);

        while (!queue.isEmpty()) {
            Node<T> current = queue.dequeue();
            if (isEqual(current.data, data)) {
                return true;
            }
            if (current.left != null) {
                queue.enqueue(current.left);
            }
            if (current.right != null) {
                queue.enqueue(current.right);
            }
        }
        return false;
    }

    public String preorder() {
        StringBuilder sb = new StringBuilder("[");
        buildPreorder(root, sb);
        return sb.append("]").toString();
    }

    public String inorder() {
        StringBuilder sb = new StringBuilder("[");
        buildInorder(root, sb);
        return sb.append("]").toString();
    }

    public String postorder() {
        StringBuilder sb = new StringBuilder("[");
        buildPostorder(root, sb);
        return sb.append("]").toString();
    }

    public String levelOrder() {
        StringBuilder sb = new StringBuilder("[");
        if (root != null) {
            AdhimQueue<Node<T>> queue = new AdhimQueue<>();
            queue.enqueue(root);
            while (!queue.isEmpty()) {
                Node<T> current = queue.dequeue();
                appendItem(sb, current.data);
                if (current.left != null) {
                    queue.enqueue(current.left);
                }
                if (current.right != null) {
                    queue.enqueue(current.right);
                }
            }
        }
        return sb.append("]").toString();
    }

    public int height() {
        return computeHeight(root);
    }

    public int countLeaves() {
        return computeLeaves(root);
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void clear() {
        root = null;
        size = 0;
    }

    @Override
    public String toString() {
        return inorder();
    }

    private void buildPreorder(Node<T> node, StringBuilder sb) {
        if (node == null) return;
        appendItem(sb, node.data);
        buildPreorder(node.left, sb);
        buildPreorder(node.right, sb);
    }

    private void buildInorder(Node<T> node, StringBuilder sb) {
        if (node == null) return;
        buildInorder(node.left, sb);
        appendItem(sb, node.data);
        buildInorder(node.right, sb);
    }

    private void buildPostorder(Node<T> node, StringBuilder sb) {
        if (node == null) return;
        buildPostorder(node.left, sb);
        buildPostorder(node.right, sb);
        appendItem(sb, node.data);
    }

    private int computeHeight(Node<T> node) {
        if (node == null) return 0;
        int leftHeight = computeHeight(node.left);
        int rightHeight = computeHeight(node.right);
        return 1 + (leftHeight > rightHeight ? leftHeight : rightHeight);
    }

    private int computeLeaves(Node<T> node) {
        if (node == null) return 0;
        if (node.left == null && node.right == null) return 1;
        return computeLeaves(node.left) + computeLeaves(node.right);
    }

    private void appendItem(StringBuilder sb, T value) {
        if (sb.length() > 1) {
            sb.append(", ");
        }
        sb.append(value);
    }

    private boolean isEqual(T a, T b) {
        if (a == null) {
            return b == null;
        }
        return a.equals(b);
    }
}
