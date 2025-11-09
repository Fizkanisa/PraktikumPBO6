# Enkapsulasi dan Inheritance
Project ini berisi latihan enkapsulasi dan inheritance 

# 1. Enkapsulasi 

Project ini berisi latihan enkapsulasi di Java dengan beberapa class: `Student`, `Student2`, `Team`, dan `ImmutableStudent`.  

---

## 1. Student.java
Class ini memiliki:
- Field `name` dan `score` **private**.
- Constructor untuk inisialisasi field.
- Getter dan Setter:
  - `setScore(int score)` membatasi nilai 0..100, jika dilanggar lempar `IllegalArgumentException`.
  - `setName(String name)` memvalidasi agar nama tidak kosong.

**Tujuan:** Menunjukkan cara enkapsulasi sederhana dengan getter/setter dan validasi.

## 2. MainStudent.java
Class main untuk menguji `Student`:
- Membuat objek `Student`.
- Menampilkan nilai awal.
- Mengubah score menggunakan setter.
- Menangani error jika score di luar batas.

**Tujuan:** Menguji kontrol akses melalui setter dan validasi.

## 3. Student2.java
Class ini lebih aman:
- Field `name` dan `score` **private**.
- Tidak ada setter untuk score.
- Score hanya bisa diubah melalui:
  - `addScore(int delta)` — menambah score dengan batas maksimal 100.
  - `reduceScore(int delta)` — mengurangi score dengan batas minimal 0.

**Tujuan:** Memberikan kontrol lebih ketat, mencegah perubahan score tidak sah.

## 4. MainStudent2.java
Class main untuk menguji `Student2`:
- Membuat objek `Student2`.
- Menambahkan dan mengurangi score.
- Menangani exception jika delta membuat score keluar batas.

**Tujuan:** Menunjukkan enkapsulasi lebih aman dibanding setter biasa.

## 5. Team.java
Class ini menyimpan daftar anggota `Student2`:
- Field `members` berupa list private.
- `addMember(Student2 s)` — menambah anggota dengan validasi null.
- `getMembers()` — mengembalikan salinan list (agar list internal tidak bisa diubah dari luar).
- `showMembers()` — menampilkan semua anggota tim.

**Tujuan:** Menunjukkan enkapsulasi koleksi dan melindungi data internal.

## 6. MainTeam.java
Class main untuk menguji `Team`:
- Menambahkan anggota tim.
- Menampilkan anggota tim.
- Menunjukkan bahwa list tidak bisa diubah langsung dari luar (`UnsupportedOperationException`).

## 7. ImmutableStudent.java
Class immutable:
- Field `name` dan `score` **final** dan private.
- Tidak ada setter.
- `withAddedScore(int delta)` — mengembalikan objek baru dengan score diperbarui, objek lama tetap sama.

**Tujuan:** Menunjukkan enkapsulasi tingkat lanjut dan objek immutable.

## 8. MainImmutable.java
Class main untuk menguji `ImmutableStudent`:
- Membuat objek immutable.
- Membuat objek baru dengan score diperbarui.
- Menunjukkan bahwa objek lama tidak berubah.


**Kesimpulan:**
- Semua class menggunakan **private field** dan method publik untuk akses.
- Validasi dilakukan di setter atau method khusus untuk menjaga data tetap valid.
- `Student2` dan `ImmutableStudent` menunjukkan cara membuat objek lebih aman dan terkendali.
- `Team` menunjukkan enkapsulasi pada koleksi untuk mencegah efek samping dari luar class.


# 2. Inheritance (Pewarisan) di Java

Project ini berisi latihan konsep **Inheritance**, **Polymorphism**, **Overriding**, dan **Abstract Class** di Java.  
Terdiri dari tiga bagian utama: `Bank`, `Kendaraan`, dan `Shape`.

---

## 1. Bank.java
Menunjukkan pewarisan antar class akun bank:
- **Account** → superclass dengan `accNo` dan `balance`.
- **SavingsAccount** → menambah `interestRate` dan method `addInterest()`.
- **CheckingAccount** → menambah `overdraftLimit`.
- **Bank (main)** → memakai array `Account[]` untuk menunjukkan **polymorphism** dan **casting** dengan `instanceof`.

**Inti:** subclass memperluas fitur superclass dan memanfaatkan pewarisan untuk kode yang lebih efisien.

---

## 2. Kendaraan.java
Contoh **method overriding** dan **polymorphism**:
- **Vehicle** → memiliki method `start()`.
- **Car** dan **Motorcycle** → override `start()` dengan perilaku berbeda.
- **Kendaraan (main)** → array `Vehicle[]` berisi berbagai objek, lalu memanggil `start()` secara polymorphic.

**Inti:** menunjukkan bahwa method yang dipanggil tergantung pada tipe objek sebenarnya (runtime), bukan tipe referensi.

---

## 3. Shape.java
Contoh **abstract class** dan **polymorphism**:
- **ShapeBase** → abstract class dengan method `area()`.
- **Triangle**, **Rectangle**, **Circle** → mengimplementasikan `area()`.
- **Shape (main)** → menghitung dan menampilkan luas tiap bentuk serta total luas.

**Inti:** memperlihatkan peran abstract class sebagai cetak biru untuk subclass.

---

## Kesimpulan
- **Inheritance** memungkinkan reuse kode dan membentuk hierarki class.  
- **Overriding** memberi fleksibilitas untuk mengubah perilaku parent.  
- **Polymorphism** membuat satu referensi dapat mewakili banyak tipe objek.  
- **Abstract class** digunakan untuk mendefinisikan struktur umum tanpa implementasi detail.  

Dengan pewarisan, program menjadi lebih **modular, fleksibel, dan mudah dikembangkan**.

