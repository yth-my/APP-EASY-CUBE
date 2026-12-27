# Easy Cube — APK Android

APK offline dari versi web Easy Cube (`docs/index.html` di repo
APP-EASY-CUBE): game Rubik 2×2–5×5, tutorial step by step dengan animasi
cube 3D di Setting, dua tombol Selesaikan: step by step (metode tutorial;
3×3 solver Kociemba gerakan tercepat) dan cepat ⚡ (solver solusi
pendek semua ukuran; 4×4/5×5 reduksi efisien, bukan optimal mutlak).

- Package: `id.edunusa.easycube`
- Versi: 1.5 (versionCode 6), minSdk 24, targetSdk 34
- Tanpa izin internet — sepenuhnya offline, isi sama dengan versi web.
- Tombol Back HP: menutup panel Selesaikan / kembali dari Setting dulu,
  baru keluar aplikasi.

## Build

`./build.sh` (aapt2 + javac + d8 + zipalign + apksigner, tanpa Gradle).
Butuh `tools/jdk` dan `tools/sdk` lokal serta password keystore lewat
environment `KS_PASS` atau file `.keystore-pass` lokal. Keystore dan
password tidak pernah masuk repo.

Catatan ikon: ikon adaptif (API 26+) memakai vector drawable di repo ini.
PNG mipmap untuk API 24–25 dibuat lokal saat build dan tidak ikut repo
(push teks saja), jadi salinan repo belum lengkap untuk build API 24–25
tanpa membuat ulang PNG ikonnya.
