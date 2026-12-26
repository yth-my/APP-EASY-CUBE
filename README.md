# APP-EASY-CUBE — Ruang Rubik

Game Rubik yang bisa dimainkan di HP dan browser: pilih ukuran **2×2, 3×3, 4×4, atau 5×5**, geser stiker untuk memutar sisi, geser latar untuk memutar pandangan. Ada tombol Acak (scramble), Reset, Batal, penghitung gerakan dan waktu, serta deteksi selesai.

Setelah diacak ada tombol **Selesaikan step by step**: kubus diperagakan menyelesaikan satu gerakan demi satu (Putar/Jeda, Maju, Mundur, Tutup), dengan tombol kontrol tepat di bawah tombol Selesaikan supaya gerakannya terlihat dan code-nya di bawah tombol-tombol itu. Khusus **3×3** memakai solver sungguhan (Kociemba dua fase) yang mencari gerakan tercepat dari posisi saat ini. Ukuran **2×2, 4×4, dan 5×5 mengikuti metode tutorial** — 2×2 tiga tahap (lapis pertama, posisikan sudut, putar sudut), 4×4/5×5 reduksi (buat center, pairing edge, parity bila muncul, lalu selesaikan seperti 3×3) — bukan mengulang urutan acakan.

Di dalam **Setting** ada tutorial cara menyelesaikan step by step yang akurat untuk 2×2, 3×3, 4×4, dan 5×5, lengkap dengan animasi gerakan cube 3D step by step di tiap code (Putar, Ulangi, Maju/Mundur, posisi sebelum dan sesudah) serta contoh diagram posisi warna sebelum code dijalankan.

## Versi web (GitHub Pages)

Versi web statis ada di folder `docs/`. Aktifkan GitHub Pages dari branch `main` folder `/docs`, lalu buka:

https://yth-my.github.io/APP-EASY-CUBE/

Satu file HTML mandiri, tanpa library eksternal, ringan dan responsif di HP.
