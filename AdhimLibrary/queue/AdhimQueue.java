package AdhimLibrary.queue;

/**
 * Implementasi Queue generik (FIFO - First In First Out)
 * berbasis singly linked node dengan pointer front dan rear.
 * Menggunakan IllegalStateException bawaan Java saat dequeue/peek pada queue kosong.
 *
 * @param <T> tipe data elemen yang disimpan
 */
public class AdhimQueue<T> {

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> front;
    private Node<T> rear;
    private int size;

    public AdhimQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void enqueue(T data) {
        Node<T> newNode = new Node<>(data);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Tidak bisa dequeue: queue masih kosong");
        }
        T removed = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return removed;
    }

    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Tidak bisa peek: queue masih kosong");
        }
        return front.data;
    }

    public T peekRear() {
        if (isEmpty()) {
            throw new IllegalStateException("Tidak bisa peekRear: queue masih kosong");
        }
        return rear.data;
    }

    public boolean contains(T data) {
        Node<T> current = front;
        while (current != null) {
            if (isEqual(current.data, data)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void clear() {
        front = null;
        rear = null;
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> current = front;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        return sb.append("]").toString();
    }

    private boolean isEqual(T a, T b) {
        if (a == null) {
            return b == null;
        }
        return a.equals(b);
    }
}
