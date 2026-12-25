import AdhimLibrary.linkedlist.AdhimLinkedList;

public class MainLinkedList {
    public static void main(String[] args) {
        AdhimLinkedList<String> list = new AdhimLinkedList<>();
        list.add("Budi");
        list.add("Ani");
        list.add("Citra");

        System.out.println("Isi list      : " + list);
        System.out.println("Terbalik      : " + list.toReverseString());
        System.out.println("Size          : " + list.size());
        System.out.println("First / Last  : " + list.getFirst() + " / " + list.getLast());
        System.out.println("get(1)        : " + list.get(1));

        list.addFirst("Dina");
        list.addAt(2, "Eko");
        System.out.println("Setelah sisip : " + list);

        String lama = list.set(2, "Farhan");
        System.out.println("set(2) lama   : " + lama + " -> " + list);

        System.out.println("contains Ani  : " + list.contains("Ani"));
        System.out.println("indexOf Citra : " + list.indexOf("Citra"));

        list.reverse();
        System.out.println("Setelah balik : " + list);

        System.out.println("remove Ani    : " + list.remove("Ani") + " -> " + list);
        System.out.println("remove Zaki   : " + list.remove("Zaki"));
        System.out.println("removeFirst   : " + list.removeFirst());
        System.out.println("removeLast    : " + list.removeLast());
        System.out.println("Sisa list     : " + list);

        list.clear();
        System.out.println("Setelah clear : size=" + list.size() + " empty=" + list.isEmpty());
        list.add("Data Baru");
        System.out.println("Pakai ulang   : " + list);

        try {
            list.get(5);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Exception     : " + e.getMessage());
        }

        AdhimLinkedList<Integer> angka = new AdhimLinkedList<>();
        angka.add(10);
        angka.add(20);
        angka.add(30);
        System.out.println("Integer list  : " + angka + " removeAt(1)=" + angka.removeAt(1) + " -> " + angka);
    }
}
