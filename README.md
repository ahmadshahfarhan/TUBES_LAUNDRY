# TUBES_LAUNDRY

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
git push -u origin feature/nama-fitur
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
