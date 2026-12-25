package AdhimLibrary.linkedlist;

/**
 * Implementasi Doubly Linked List generik.
 * Menyimpan referensi ke head dan tail sehingga penambahan maupun
 * penghapusan di kedua ujung dapat berjalan dalam waktu O(1).
 *
 * @param <T> tipe data elemen yang disimpan
 */
public class AdhimLinkedList<T> {

    private static class Node<T> {
        T data;
        Node<T> prev;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public AdhimLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void add(T data) {
        addLast(data);
    }

    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    public void addLast(T data) {
        Node<T> newNode = new Node<>(data);
        if (tail == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    public void addAt(int index, T data) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Indeks tidak valid: " + index + ", size: " + size);
        }
        if (index == 0) {
            addFirst(data);
            return;
        }
        if (index == size) {
            addLast(data);
            return;
        }

        Node<T> current = nodeAt(index);
        Node<T> before = current.prev;
        Node<T> newNode = new Node<>(data);

        newNode.prev = before;
        newNode.next = current;
        before.next = newNode;
        current.prev = newNode;
        size++;
    }

    public T getFirst() {
        if (head == null) {
            throw new IllegalStateException("List masih kosong");
        }
        return head.data;
    }

    public T getLast() {
        if (tail == null) {
            throw new IllegalStateException("List masih kosong");
        }
        return tail.data;
    }

    public T get(int index) {
        checkElementIndex(index);
        return nodeAt(index).data;
    }

    public T set(int index, T data) {
        checkElementIndex(index);
        Node<T> target = nodeAt(index);
        T oldData = target.data;
        target.data = data;
        return oldData;
    }

    public T removeFirst() {
        if (head == null) {
            throw new IllegalStateException("List masih kosong");
        }
        T removed = head.data;
        head = head.next;
        if (head == null) {
            tail = null;
        } else {
            head.prev = null;
        }
        size--;
        return removed;
    }

    public T removeLast() {
        if (tail == null) {
            throw new IllegalStateException("List masih kosong");
        }
        T removed = tail.data;
        tail = tail.prev;
        if (tail == null) {
            head = null;
        } else {
            tail.next = null;
        }
        size--;
        return removed;
    }

    public T removeAt(int index) {
        checkElementIndex(index);
        if (index == 0) {
            return removeFirst();
        }
        if (index == size - 1) {
            return removeLast();
        }
        return unlink(nodeAt(index));
    }

    public boolean remove(T data) {
        Node<T> current = head;
        while (current != null) {
            if (isEqual(current.data, data)) {
                unlink(current);
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public boolean contains(T data) {
        return indexOf(data) != -1;
    }

    public int indexOf(T data) {
        Node<T> current = head;
        int idx = 0;
        while (current != null) {
            if (isEqual(current.data, data)) {
                return idx;
            }
            current = current.next;
            idx++;
        }
        return -1;
    }

    public void reverse() {
        Node<T> current = head;
        Node<T> temp = null;

        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev;
        }

        temp = head;
        head = tail;
        tail = temp;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        return sb.append("]").toString();
    }

    public String toReverseString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> current = tail;
        while (current != null) {
            sb.append(current.data);
            if (current.prev != null) {
                sb.append(", ");
            }
            current = current.prev;
        }
        return sb.append("]").toString();
    }

    private void checkElementIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Indeks tidak valid: " + index + ", size: " + size);
        }
    }

    // Mulai traversal dari ujung terdekat agar rata-rata langkah lebih sedikit
    private Node<T> nodeAt(int index) {
        if (index < size / 2) {
            Node<T> current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
            return current;
        } else {
            Node<T> current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
            return current;
        }
    }

    private T unlink(Node<T> node) {
        T data = node.data;
        Node<T> prevNode = node.prev;
        Node<T> nextNode = node.next;

        if (prevNode == null) {
            head = nextNode;
        } else {
            prevNode.next = nextNode;
        }

        if (nextNode == null) {
            tail = prevNode;
        } else {
            nextNode.prev = prevNode;
        }

        size--;
        return data;
    }

    private boolean isEqual(T a, T b) {
        if (a == null) {
            return b == null;
        }
        return a.equals(b);
    }
}
