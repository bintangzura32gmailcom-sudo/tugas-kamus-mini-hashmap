# tugas-kamus-mini-hashmap
# Kamus Mini (Inggris - Indonesia)

Tugas Mata Kuliah **Struktur Data** — Implementasi `java.util.HashMap` pada Aplikasi GUI Java.

## Identitas Kelompok
* **Bintang Zura Mahendra 1** (202510370110296)
* **Naysila Putri Ruanda  2** (202510370110307)


## Deskripsi Fitur
1. **Penyimpanan Key-Value dengan `HashMap`:** Menggunakan `HashMap<String, String>` yang menyimpan 115 kosakata bahasa Inggris sebagai *Key* dan terjemahan bahasa Indonesia sebagai *Value* dengan kompleksitas pencarian rata-rata $O(1)$.
2. **Antarmuka GUI Interaktif (Java Swing):** Dilengkapi kolom input **Kata**, kolom hasil **Terjemahan**, serta tombol **Terjemahkan** (mendukung klik tombol maupun penekanan tombol `Enter`).
3. **Case-Insensitive Search:** Input otomatis diubah ke huruf kecil (`toLowerCase()`) dan dibersihkan dari spasi berlebih (`trim()`) agar pencarian tetap akurat meskipun pengguna mengetik huruf kapital.
4. **Penanganan Exception (`KataTidakDitemukanException`):** Apabila kata yang dicari tidak tersedia di dalam `HashMap` (`kamus.get(key) == null`), sistem melemparkan *Exception* dan menampilkan dialog peringatan **`Kata tidak ada di kamus`**.

## Screenshot Aplikasi

### 1. Tampilan Utama & Pencarian Berhasil
![Pencarian Berhasil] <img width="1916" height="1078" alt="Screenshot 2026-12-08 023146" src="https://github.com/user-attachments/assets/99130d53-00e3-4a37-9e55-14a8c3e604e6" />


### 2. Penanganan Exception (Kata Tidak Ditemukan)
![Kata Tidak Ada di Kamus]<img width="1917" height="1078" alt="Screenshot 2026-12-08 023200" src="https://github.com/user-attachments/assets/93eb4433-94c3-463b-95f5-11d2c9f78134" />


## Cara Menjalankan Program
1. Pastikan Java Development Kit (JDK) sudah terinstal.
2. Kompilasi kode sumber:
   ```bash
   javac KamusMini.java
