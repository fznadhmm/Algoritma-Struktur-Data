import AdhimLibrary.queue.AdhimQueue;

public class MainQueue {
    public static void main(String[] args) {
        AdhimQueue<String> antrean = new AdhimQueue<>();
        antrean.enqueue("Andi");
        antrean.enqueue("Bima");
        antrean.enqueue("Cici");

        System.out.println("Isi queue     : " + antrean);
        System.out.println("Size          : " + antrean.size());
        System.out.println("Front / Rear  : " + antrean.peek() + " / " + antrean.peekRear());
        System.out.println("contains Bima : " + antrean.contains("Bima"));

        System.out.println("Dequeue       : " + antrean.dequeue());
        System.out.println("Dequeue       : " + antrean.dequeue());
        System.out.println("Sisa          : " + antrean);

        antrean.clear();
        System.out.println("Setelah clear : size=" + antrean.size() + " empty=" + antrean.isEmpty());

        antrean.enqueue("Dedi");
        System.out.println("Pakai ulang   : " + antrean);
        antrean.dequeue();

        try {
            antrean.dequeue();
        } catch (IllegalStateException e) {
            System.out.println("Exception     : " + e.getMessage());
        }

        AdhimQueue<Integer> nomor = new AdhimQueue<>();
        nomor.enqueue(1);
        nomor.enqueue(2);
        nomor.enqueue(3);
        System.out.println("Queue angka   : " + nomor + " | dequeue=" + nomor.dequeue());
    }
}
