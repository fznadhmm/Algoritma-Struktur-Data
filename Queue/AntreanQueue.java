package Queue;

public class AntreanQueue {
    private int maxCapacity;
    private int[] data;
    private int front;
    private int rear;
    private int size;

    // Constructor untuk inisialisasi queue
    public AntreanQueue(int capacity) {
        this.maxCapacity = capacity;
        this.data = new int[maxCapacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    // Mengecek apakah queue kosong
    public boolean isEmpty() {
        return size == 0;
    }

    // Mengecek apakah queue penuh
    public boolean isFull() {
        return size == maxCapacity;
    }

    // Menambahkan data ke dalam queue (Enqueue)
    public void enqueue(int value) {
        if (isFull()) {
            System.out.println("Gagal: Queue sudah penuh!");
        } else {
            rear = (rear + 1) % maxCapacity; // efek circular
            data[rear] = value;
            size++;
            System.out.println("Berhasil: " + value + " masuk ke antrean.");
        }
    }

    // Mengeluarkan data dari queue (Dequeue)
    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Gagal: Queue masih kosong!");
        } else {
            int value = data[front];
            front = (front + 1) % maxCapacity; // efek circular
            size--;
            System.out.println("Berhasil: " + value + " keluar dari antrean.");
        }
    }

    // Melihat data yang ada di paling depan (Peek)
    public void peek() {
        if (isEmpty()) {
            System.out.println("Queue kosong, tidak ada data di depan.");
        } else {
            System.out.println("Data paling depan saat ini: " + data[front]);
        }
    }

    // Menampilkan seluruh isi queue
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue kosong.");
        } else {
            System.out.print("Isi antrean saat ini (Depan -> Belakang): ");
            int count = 0;
            int i = front;
            while (count < size) {
                System.out.print(data[i] + " ");
                i = (i + 1) % maxCapacity; // bergerak secara circular
                count++;
            }
            System.out.println();
        }
    }
}