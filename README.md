# Praktikum 5 — Lifecycle, State & Logcat

## Jawaban Checkpoint

### 1. Callback apa saja yang berjalan pada MainActivity saat DetailActivity dibuka, dan mengapa onDestroy() tidak termasuk?
* Callback yang berjalan pada `MainActivity` saat `DetailActivity` dibuka adalah `onPause()`, `onStop()`, dan `onSaveInstanceState()`.
* `onDestroy()` tidak termasuk karena `MainActivity` tidak dihancurkan, melainkan hanya berpindah ke latar belakang (*stopped*) dan tetap disimpan di *back stack* agar siap ditampilkan kembali saat tombol Back ditekan.

### 2. Mengapa EditText pada form pulih sendiri setelah rotasi, sedangkan sortByNim tidak?
* Komponen view yang memiliki `android:id` (seperti `EditText`) otomatis menyimpan dan memulihkan state tampilannya oleh sistem Android saat terjadi perubahan konfigurasi (*configuration change*).
* `sortByNim` merupakan variabel di dalam class Kotlin `MainActivity` yang ikut terhapus bersama instance Activity lama saat rotasi, sehingga perlu disimpan ke `Bundle` lewat `onSaveInstanceState()` dan dipulihkan kembali.

### 3. Apa perbedaan data yang cocok disimpan di Bundle dan data yang harus disimpan di database?
* `Bundle` (melalui `onSaveInstanceState()`) cocok untuk data state sementara berukuran kecil dan bertipe sederhana (seperti `Boolean`, `Int`, atau `String` penanda urutan dan counter) agar bertahan saat Activity dibuat ulang akibat rotasi atau tekanan memori.
* Database (seperti SQLite melalui `DatabaseHelper`) digunakan untuk menyimpan data aplikasi yang permanen dan terstruktur (seperti data mahasiswa) agar tetap ada meskipun aplikasi ditutup atau perangkat dimulai ulang.
