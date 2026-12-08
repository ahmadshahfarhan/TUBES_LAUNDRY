# TUBES_LAUNDRY

### Fitur"
1. login (single role)
==== Sistem Laundry ====

identitas kelompok:
username:
password:

=========================

if username T DAN password F = "username/password salah"

2. daftar menu:

- tambah transaksi 
	- kategori pencucian (cuci kering, cuci setrika, setrika saja, cuci basah, satuan)  
		jika user pilih kategori satuan -> input(keterangan_barang, tentukan harga) 
	
	- pilih layanan (reguler (3 hari), express (1 hari), premium (6 jam))
	
	- metode pengambilan (diantar, diambil sendiri)
		- pilihan kendaraan yang diantar (mobil pickup, motor) 

	- input (tanggal(auto generate), nama, alamat, no telp, berat(kg)keterangan) -> transaksi

	- payment (cash, qris)

	- cetak nota(harga) 


	
- riwayat transaksi (transaksi hari ini)
	
- rekap transaksi (semua transaksi)





Repository project tugas besar Laundry – ALPRO.

## ⚠️ IMPORTANT: RULES & COLLABORATION

Untuk menjaga kestabilan project dan menghindari konflik kode, seluruh anggota tim WAJIB mengikuti aturan berikut.

### 1. PROTECTED MAIN BRANCH

**DILARANG KERAS mengubah atau melakukan push langsung ke branch `main` tanpa persetujuan pemilik repository.**

Branch `main` merupakan branch utama yang berisi kode project yang sudah disetujui.

### 2. WORKFLOW PENGERJAAN

Setiap anggota tim wajib membuat branch masing-masing sebelum mulai mengerjakan fitur atau melakukan perubahan kode.

Contoh:

SAVE PORJECT DULU (CTRL + S) BARU COMMIT PUSH KE GITHUB

```bash
# Mengambil update terbaru
git pull origin main

# Membuat branch baru
git checkout -b feature/nama-fitur

# Menambahkan perubahan
git add .

# Commit perubahan
git commit -m "Menambahkan fitur ..."

# Push branch ke GitHub
git push 
```

### 3. MERGE KE MAIN

- Setiap perubahan harus melalui Pull Request (PR).
- Dilarang melakukan merge ke `main` tanpa persetujuan pemilik repository.
- Pastikan kode sudah diperiksa dan tidak menyebabkan error sebelum di-merge.
- Jika terdapat konflik, selesaikan terlebih dahulu sebelum melakukan merge.

### 4. LARANGAN

- Jangan melakukan `git push origin main` secara langsung.
- Jangan menghapus branch `main`.
- Jangan mengubah atau menghapus kode milik anggota lain tanpa koordinasi.
- Jangan melakukan force push (`git push --force`) ke branch utama.
- Jangan mengunggah file sensitif seperti `.env`, password, atau API key.

### 5. TUJUAN ATURAN

Aturan ini dibuat untuk:
- Menjaga kode utama tetap aman.
- Menghindari konflik antaranggota.
- Memudahkan proses pengembangan bersama.
- Memastikan setiap perubahan dapat diperiksa sebelum masuk ke branch utama.

**REMINDER: Think before you push. Keep MAIN safe!**

---

*Repository: TUBES_LAUNDRY*  
*Project: Tugas Besar ALPRO*
