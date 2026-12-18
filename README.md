# 🧺 TUBES_LAUNDRY
### Sistem Informasi Manajemen Laundry

Aplikasi berbasis Java untuk membantu proses pengelolaan transaksi laundry, mulai dari pencatatan pesanan, pemilihan layanan, pembayaran, hingga pengelolaan riwayat dan rekap transaksi.

---

## 📌 Identitas Kelompok

| Informasi | Keterangan |
|---|---|
| Nama Proyek | Sistem Informasi Laundry |
| Mata Kuliah | Tugas Besar (TUBES) |
| Bahasa Pemrograman | Java |
| Jenis Aplikasi | Desktop / Console Application |
| Sistem Login | Single Role |

---

## 🚀 Fitur Aplikasi

### 1. Login
Sistem menggunakan autentikasi single role untuk membatasi akses pengguna.

```text
================================
         SISTEM LAUNDRY
================================

Identitas Kelompok : [Nama Kelompok]
Username           : 
Password           : 

================================
```
	
- riwayat transaksi (transaksi hari ini)
	

### 2. Menu Utama

Setelah berhasil login, pengguna akan diarahkan ke menu utama aplikasi.

=======
- Pengguna harus memasukkan username dan password.
- Sistem melakukan validasi kredensial.
- Jika username atau password salah, sistem menampilkan pesan:

```text
Username atau password salah!
```

### 2. Menu Utama

Setelah berhasil login, pengguna akan diarahkan ke menu utama aplikasi.

>>>>>>> e1316736cefdbcbbc2f34718b2d9d5337ba4e8c7
```text
================================
          MENU LAUNDRY
================================

1. Tambah Transaksi
2. Riwayat Transaksi
3. Rekap Transaksi
4. Keluar

================================
Pilih Menu :
```

### 3. Tambah Transaksi

Fitur untuk mencatat transaksi laundry baru dengan beberapa tahapan berikut.

**A. Kategori Pencucian**

Pengguna dapat memilih jenis layanan pencucian:

- Cuci Kering
- Cuci Setrika
- Setrika Saja
- Cuci Basah
- Satuan

Khusus kategori **Satuan**, pengguna dapat memasukkan:
- Nama atau keterangan barang.
- Harga layanan yang ditentukan.

**B. Pilihan Layanan**

Pengguna dapat menentukan kecepatan pengerjaan laundry:

| Layanan | Estimasi Waktu |
|---|---|
| Reguler | 3 Hari |
| Express | 1 Hari |
| Premium | 6 Jam |

**C. Metode Pengambilan**

Terdapat dua pilihan metode pengambilan:

1. **Diantar**
   - Mobil Pickup
   - Motor
2. **Diambil Sendiri**

**D. Data Pelanggan dan Transaksi**

Data yang perlu dimasukkan ketika membuat transaksi:

- Tanggal transaksi (otomatis).
- Nama pelanggan.
- Alamat pelanggan.
- Nomor telepon.
- Berat cucian (kg).
- Keterangan tambahan.

**E. Metode Pembayaran**

Pengguna dapat memilih metode pembayaran:

- Cash
- QRIS

**F. Cetak Nota**

Setelah transaksi berhasil dibuat, sistem dapat menampilkan atau mencetak nota yang berisi:

- Nomor transaksi.
- Tanggal transaksi.
- Identitas pelanggan.
- Detail kategori pencucian.
- Jenis layanan.
- Metode pengambilan.
- Berat atau jumlah barang.
- Rincian biaya.
- Total pembayaran.
- Metode pembayaran.

### 4. Riwayat Transaksi

Menampilkan daftar transaksi yang dibuat pada hari berjalan.

Informasi yang ditampilkan:
- Nomor transaksi.
- Nama pelanggan.
- Tanggal transaksi.
- Total pembayaran.
- Status atau detail transaksi.

### 5. Rekap Transaksi

Menampilkan keseluruhan data transaksi yang telah tercatat di dalam sistem.

Informasi yang tersedia:
- Seluruh transaksi.
- Data pelanggan.
- Total pendapatan.
- Rincian transaksi.
- Rekap berdasarkan data transaksi.

---

## 📂 Struktur Menu Aplikasi

```text
SISTEM LAUNDRY
│
├── Login
│
└── Menu Utama
    │
    ├── 1. Tambah Transaksi
    │   ├── Kategori Pencucian
    │   ├── Pilihan Layanan
    │   ├── Metode Pengambilan
    │   ├── Data Pelanggan
    │   ├── Metode Pembayaran
    │   └── Cetak Nota
    │
    ├── 2. Riwayat Transaksi
    │
    ├── 3. Rekap Transaksi
    │
    └── 4. Keluar
```

---

## 🌿 Git Workflow & Collaboration Rules

Untuk menjaga konsistensi kode dan menghindari konflik ketika bekerja secara berkelompok, setiap anggota wajib mengikuti aturan Git berikut.

### ⚠️ Aturan Sebelum Push

1. Pastikan seluruh perubahan kode sudah disimpan (`Ctrl + S`).
2. Pastikan perubahan sudah diuji dan tidak menyebabkan error.
3. Jangan mengerjakan fitur langsung pada branch `main`.
4. Setiap anggota wajib menggunakan branch masing-masing sesuai fitur yang dikerjakan.
5. Lakukan pull terlebih dahulu sebelum memulai pekerjaan.

### 1. Mengambil Update Terbaru

```bash
git checkout main
git pull origin main
```

### 2. Membuat Branch Baru

Buat branch sesuai fitur yang sedang dikerjakan.

```bash
git checkout -b feature/nama-fitur
```

Contoh:

```bash
git checkout -b feature/tambah-transaksi
git checkout -b feature/riwayat-transaksi
git checkout -b feature/login
```

### 3. Menambahkan Perubahan

Pastikan file sudah disimpan terlebih dahulu.

```bash
git add .
```

### 4. Melakukan Commit

Gunakan pesan commit yang menjelaskan perubahan secara singkat dan jelas.

```bash
git commit -m "feat: menambahkan fitur transaksi laundry"
```

### 5. Push Branch ke GitHub

```bash
git push -u origin feature/nama-fitur
```

### 6. Merge ke Main

Setelah fitur selesai dan sudah diuji:

1. Buka repository GitHub.
2. Buat Pull Request dari branch fitur menuju `main`.
3. Lakukan pemeriksaan kode (Code Review).
4. Jika sudah disetujui, lakukan merge ke `main`.

---

## 📝 Commit Message Convention

Gunakan format commit berikut agar riwayat perubahan lebih mudah dibaca.

| Prefix | Penggunaan |
|---|---|
| `feat:` | Menambahkan fitur baru |
| `fix:` | Memperbaiki bug |
| `refactor:` | Merapikan struktur kode |
| `docs:` | Mengubah dokumentasi |
| `style:` | Mengubah format atau tampilan kode |
| `test:` | Menambahkan atau memperbaiki pengujian |

Contoh:

```bash
git commit -m "feat: menambahkan fitur login"
git commit -m "fix: memperbaiki validasi transaksi"
git commit -m "docs: memperbarui README"
```

---

## 🤝 Team Collaboration

Seluruh anggota kelompok diharapkan untuk:

- Bertanggung jawab terhadap fitur yang dikerjakan.
- Menggunakan branch masing-masing.
- Tidak melakukan push langsung ke branch `main`.
- Melakukan testing sebelum mengirim Pull Request.
- Menjaga konsistensi penamaan variabel, method, dan class.
- Menginformasikan perubahan yang berpotensi memengaruhi pekerjaan anggota lain.

---

**Happy Coding! 🚀**

*Build together, learn together, and grow together.*
