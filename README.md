# WhatsApp Security Checker

Aplikasi Android native sederhana untuk:
- mendeteksi apakah WhatsApp Messenger dan WhatsApp Business terpasang;
- membaca `versionName` aplikasi;
- membandingkannya dengan ambang versi perbaikan yang dicantumkan pada advisory November 2026;
- membuka halaman Google Play resmi untuk pembaruan.

## Build APK
1. Buka folder proyek ini menggunakan Android Studio.
2. Pastikan Android SDK Platform 35 dan JDK 17 tersedia.
3. Pilih **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. APK debug biasanya muncul di `app/build/outputs/apk/debug/app-debug.apk`.

Alternatif terminal:
```bash
gradle assembleDebug
```

## Batasan
- Ini pemeriksa versi, bukan pemindai kode internal WhatsApp.
- Tidak membaca pesan, database, kontak, file pribadi, atau kredensial.
- Tidak mengirim data ke server.
- Tidak dapat menjamin perangkat bebas dari eksploitasi.
- Ambang versi bisa berubah; perbarui berdasarkan advisory resmi terbaru.

Rujukan:
- https://www.whatsapp.com/security/advisories/2026/
- https://www.cert-in.org.in/s2cMainServlet?VLCODE=CIVN-2026-0576&pageid=PUBVLNOTES01


## Build otomatis di GitHub Actions (tanpa Android Studio)
1. Buat repository baru di GitHub.
2. Upload seluruh isi folder proyek ini ke root repository (jangan upload ZIP sebagai satu file).
3. Pastikan `.github/workflows/android-apk.yml` ikut ter-upload.
4. Buka tab **Actions** pada repository.
5. Pilih workflow **Build Android APK**, lalu tekan **Run workflow** (atau tunggu build otomatis setelah push).
6. Buka run terbaru yang berstatus hijau.
7. Di bagian **Artifacts**, unduh `WhatsAppSecurityChecker-debug-apk`.
8. Ekstrak ZIP artifact untuk mendapatkan `app-debug.apk`.

Workflow memakai JDK 17 dan Gradle 8.9, lalu menjalankan `gradle assembleDebug`.
