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


GIT RULES:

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