package AdhimLibrary.stack;

/**
 * Implementasi Stack generik (LIFO - Last In First Out)
 * berbasis singly linked node.
 * Menggunakan IllegalStateException bawaan Java saat pop/peek pada stack kosong.
 *
 * @param <T> tipe data elemen yang disimpan
 */
public class AdhimStack<T> {

    private static class Node<T> {
        T data;
        Node<T> below;

        Node(T data, Node<T> below) {
            this.data = data;
            this.below = below;
        }
    }

    private Node<T> top;
    private int size;

    public AdhimStack() {
        this.top = null;
        this.size = 0;
    }

    public void push(T data) {
        top = new Node<>(data, top);
        size++;
    }

    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Tidak bisa pop: stack masih kosong");
        }
        T removed = top.data;
        top = top.below;
        size--;
        return removed;
    }

    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Tidak bisa peek: stack masih kosong");
        }
        return top.data;
    }

    public boolean contains(T data) {
        return search(data) != -1;
    }

    /** Posisi elemen berbasis 1 dari atas, atau -1 jika tidak ada. */
    public int search(T data) {
        Node<T> current = top;
        int position = 1;
        while (current != null) {
            if (isEqual(current.data, data)) {
                return position;
            }
            current = current.below;
            position++;
        }
        return -1;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void clear() {
        top = null;
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("top [");
        Node<T> current = top;
        while (current != null) {
            sb.append(current.data);
            if (current.below != null) {
                sb.append(", ");
            }
            current = current.below;
        }
        return sb.append("] bottom").toString();
    }

    private boolean isEqual(T a, T b) {
        if (a == null) {
            return b == null;
        }
        return a.equals(b);
    }
}
