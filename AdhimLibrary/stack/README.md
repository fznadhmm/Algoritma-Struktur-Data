# stack

Package ini berisi implementasi **Stack** generik berprinsip **LIFO** (*Last In First Out*) serta utilitas **konversi ekspresi infix ke postfix** yang menggunakan `AdhimStack`.

## File

| File | Keterangan |
|------|------------|
| `AdhimStack.java` | Stack generik berbasis singly linked node |
| `InfixToPostfix.java` | Konversi ekspresi aritmatika infix ke postfix |

## `AdhimStack<T>`

### Konsep & Invariant ADT
- `size == 0` jika dan hanya jika `top == null`.
- Elemen di `top` selalu merupakan elemen yang paling terakhir dimasukkan (`push`).
- Tidak menggunakan file custom exception terpisah; `pop()` dan `peek()` pada stack kosong melempar `IllegalStateException` bawaan Java.

### Method Publik

| Method | Deskripsi | Kompleksitas |
|--------|-----------|--------------|
| `void push(T data)` | Menumpuk elemen baru di bagian atas | O(1) |
| `T pop()` | Menghapus dan mengembalikan elemen paling atas | O(1) |
| `T peek()` | Melihat elemen paling atas tanpa menghapus | O(1) |
| `boolean contains(T data)` | Mengecek keberadaan elemen | O(n) |
| `int search(T data)` | Posisi elemen berbasis 1 dari atas (`-1` jika tidak ada) | O(n) |
| `boolean isEmpty()` / `int size()` / `void clear()` | Informasi status dan reset | O(1) |
| `String toString()` | Format iteratif `top [c, b, a] bottom` | O(n) |

## `InfixToPostfix`

Utilitas statis untuk mengubah notasi infix menjadi postfix (dipisah spasi antar token) dengan memakai `AdhimStack<Character>`.

| Method | Deskripsi | Kompleksitas |
|--------|-----------|--------------|
| `static String convert(String infix)` | Mengubah ekspresi infix menjadi postfix | O(n) |

Fitur yang didukung:
- Operand berupa huruf, angka multi-digit, underscore (`_`), dan titik desimal (`.`).
- Tanda kurung `(` dan `)`.
- Operator `+`, `-` (prioritas 1), `*`, `/`, `%` (prioritas 2), dan `^` (prioritas 3, bersifat *right-associative* sehingga `2 ^ 3 ^ 2` → `2 3 2 ^ ^`).
- Ekspresi kosong, karakter tak dikenal, operator/operand hilang, atau kurung tidak berpasangan akan melempar `IllegalArgumentException`.

## Contoh Singkat

```java
import AdhimLibrary.stack.AdhimStack;
import AdhimLibrary.stack.InfixToPostfix;

AdhimStack<Integer> stack = new AdhimStack<>();
stack.push(10);
stack.push(20);
System.out.println(stack.peek()); // 20
System.out.println(stack.pop());  // 20

String postfix = InfixToPostfix.convert("(A + B) * (C - D)");
System.out.println(postfix);      // A B + C D - *
```

Lihat contoh lengkapnya di [../demo/MainStack.java](../demo/MainStack.java).
