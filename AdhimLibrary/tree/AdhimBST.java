package AdhimLibrary.tree;

import AdhimLibrary.queue.AdhimQueue;

/**
 * Implementasi Binary Search Tree (BST) generik.
 * Nilai di subpohon kiri lebih kecil dari parent, kanan lebih besar.
 * Data duplikat dan null diabaikan.
 *
 * @param <T> tipe data elemen yang mengimplementasikan Comparable
 */
public class AdhimBST<T extends Comparable<T>> {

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

    public AdhimBST() {
        this.root = null;
        this.size = 0;
    }

    public boolean insert(T data) {
        if (data == null) {
            return false;
        }
        if (root == null) {
            root = new Node<>(data);
            size++;
            return true;
        }

        Node<T> current = root;
        while (true) {
            int cmp = data.compareTo(current.data);
            if (cmp < 0) {
                if (current.left == null) {
                    current.left = new Node<>(data);
                    size++;
                    return true;
                }
                current = current.left;
            } else if (cmp > 0) {
                if (current.right == null) {
                    current.right = new Node<>(data);
                    size++;
                    return true;
                }
                current = current.right;
            } else {
                return false;
            }
        }
    }

    public boolean contains(T data) {
        if (data == null) {
            return false;
        }
        Node<T> current = root;
        while (current != null) {
            int cmp = data.compareTo(current.data);
            if (cmp == 0) {
                return true;
            }
            current = (cmp < 0) ? current.left : current.right;
        }
        return false;
    }

    public boolean delete(T data) {
        if (data == null || root == null) {
            return false;
        }
        int sizeBefore = size;
        root = deleteNode(root, data);
        return size < sizeBefore;
    }

    public T findMin() {
        if (root == null) {
            throw new IllegalStateException("BST masih kosong");
        }
        return minNode(root).data;
    }

    public T findMax() {
        if (root == null) {
            throw new IllegalStateException("BST masih kosong");
        }
        Node<T> current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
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

    private Node<T> deleteNode(Node<T> node, T target) {
        if (node == null) {
            return null;
        }

        int cmp = target.compareTo(node.data);
        if (cmp < 0) {
            node.left = deleteNode(node.left, target);
        } else if (cmp > 0) {
            node.right = deleteNode(node.right, target);
        } else {
            if (node.left == null) {
                size--;
                return node.right;
            }
            if (node.right == null) {
                size--;
                return node.left;
            }
            Node<T> successor = minNode(node.right);
            node.data = successor.data;
            node.right = deleteNode(node.right, successor.data);
        }
        return node;
    }

    private Node<T> minNode(Node<T> node) {
        Node<T> current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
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
        int left = computeHeight(node.left);
        int right = computeHeight(node.right);
        return 1 + (left > right ? left : right);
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
}
