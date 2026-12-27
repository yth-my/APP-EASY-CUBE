# APP-EASY-CUBE — Ruang Rubik

Game Rubik yang bisa dimainkan di HP dan browser: pilih ukuran **2×2, 3×3, 4×4, atau 5×5**, geser stiker untuk memutar sisi, geser latar untuk memutar pandangan. Ada tombol Acak (scramble), Reset, Batal, penghitung gerakan dan waktu, serta deteksi selesai.

Setelah diacak ada **dua tombol Selesaikan**, kubus diperagakan menyelesaikan satu gerakan demi satu (Putar/Jeda, Maju, Mundur, Tutup), dengan tombol kontrol tepat di bawah kedua tombol Selesaikan supaya gerakannya terlihat, hitungan putaran ringkas (mis. Putaran 1/152) yang ikut berubah saat Putar/Maju/Mundur, slider **Kecepatan** 0,25×–2× (default lambat 0,5×, tersimpan di perangkat, berlaku juga untuk animasi tutorial 3D di Setting), dan code-nya di bawah tombol-tombol itu (tanpa tulisan penjelasan cara):

1. **Selesaikan step by step** — mengikuti metode tutorial pemula: 2×2 tiga tahap (lapis pertama, posisikan sudut, putar sudut), 3×3 tujuh tahap (cross putih, sudut lapis pertama, lapis kedua, cross kuning, samakan tepi, posisikan sudut, putar sudut), 4×4/5×5 reduksi (buat center, pairing edge, parity bila muncul, lalu selesaikan seperti 3×3 pemula).
2. **Selesaikan cepat ⚡** — gerakan tercepat dari posisi saat ini untuk semua ukuran 2×2–5×5, bukan mengulang urutan acakan: 2×2 pencarian dua arah solusi terpendek, 3×3 Kociemba (sekitar 18–22 gerakan), 4×4/5×5 reduksi efisien (center bar insertion, pairing edge pencarian, parity, lalu 3×3 tercepat, urutan dikompresi) — solusi terpendek yang bisa dicari di HP, **bukan optimal mutlak** untuk 4×4/5×5.

Di dalam **Setting** ada tutorial cara menyelesaikan step by step yang akurat untuk 2×2, 3×3, 4×4, dan 5×5, lengkap dengan animasi gerakan cube 3D step by step di tiap code (Putar, Ulangi, Maju/Mundur, posisi sebelum dan sesudah) serta contoh diagram posisi warna sebelum code dijalankan.

## Versi web (GitHub Pages)

Versi web statis ada di folder `docs/`. Aktifkan GitHub Pages dari branch `main` folder `/docs`, lalu buka:

https://yth-my.github.io/APP-EASY-CUBE/

Satu file HTML mandiri, tanpa library eksternal, ringan dan responsif di HP.
