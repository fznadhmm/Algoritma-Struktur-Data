package Queue;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan kapasitas maksimal Queue: ");
        int kapasitas = input.nextInt();
        
        // Memanggil class AntreanQueue dari file sebelah
        AntreanQueue antrean = new AntreanQueue(kapasitas);
        int pilihan;

        // Loop menu interaktif
        do {
            System.out.println("\n=== MENU QUEUE ===");
            System.out.println("1. Enqueue (Tambah Data)");
            System.out.println("2. Dequeue (Keluarkan Data)");
            System.out.println("3. Peek (Lihat Data Terdepan)");
            System.out.println("4. Display (Tampilkan Semua)");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu (1-5): ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan angka: ");
                    int angka = input.nextInt();
                    antrean.enqueue(angka);
                    break;
                case 2:
                    antrean.dequeue();
                    break;
                case 3:
                    antrean.peek();
                    break;
                case 4:
                    antrean.display();
                    break;
                case 5:
                    System.out.println("Program selesai. Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 5);

        input.close();
    }
}