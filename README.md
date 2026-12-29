# Jadwal Sholat Offline — APK Aja

Aplikasi Android offline buatan [APK Aja](https://apkaja.com/apk/jadwal-sholat/). Jadwal dihitung dari koordinat kota dengan algoritma NOAA (bukan salinan tabel resmi Kemenag) sehingga bisa berbeda ±2–3 menit; jadwal resmi tetap mengacu pada Kemenag RI dan majelis/ormas masing-masing. Tanpa iklan, tanpa pelacakan.

## Fitur

- **Jadwal sholat 5 waktu + imsak & terbit** untuk kota pilihanmu, dihitung langsung di HP dengan algoritma astronomi (sudut Kemenag RI: Subuh 20°, Isya 18°, Ashar bayangan 1×).
- **70+ kota & kabupaten** di seluruh Indonesia sudah tertanam di aplikasi: Jakarta, Surabaya, Bandung, Medan, Semarang, Makassar, Palembang, Bekasi, Depok, Tangerang, Bogor, Yogyakarta, Malang, Solo, Denpasar, Balikpapan, Jayapura, dan lainnya.
- **Hitung mundur ke waktu sholat berikutnya** (jam, menit, detik) yang berjalan real-time, plus sorotan baris waktu sholat yang akan datang.
- **Tabel jadwal satu bulan penuh** (Subuh, Dzuhur, Ashar, Magrib, Isya) dengan tombol pindah bulan, dan tanggal Hijriyah (perkiraan) di layar utama.
- Pilihan kota tersimpan otomatis; **tanpa iklan, tanpa izin, tanpa internet, tanpa GPS**.

## Patokan perhitungan

| Bagian | Patokan |
|---|---|
| Sudut Subuh / Isya | 20° / 18° di bawah ufuk (metode Kemenag RI) |
| Terbit & Magrib | ketinggian Matahari −0,833° (refraksi + semi-diameter) |
| Dzuhur | transit Matahari (solar noon) waktu setempat |
| Ashar | bayangan = panjang benda (mazhab Syafi'i), altitude = arctan(1 ÷ (1 + tan|φ − δ|)) |
| Imsak | Subuh dikurangi 10 menit |
| Dzuhur / Ashar | mengikuti rumus hour angle: cos H = (sin α − sin φ sin δ) ÷ (cos φ cos δ) |
| Zona waktu | WIB (UTC+7), WITA (UTC+8), WIT (UTC+9) sesuai kota |
| Ihtiyat | +2 menit untuk Subuh, Dzuhur, Ashar, Magrib, Isya; Terbit dikurangi 2 menit (kebiasaan tabel Kemenag) |

## Unduh

APK resmi hanya dirilis lewat **GitHub Releases** repositori ini:

- [Rilis terbaru](../../releases/latest) — `apkaja-sholat-1.0.0.apk` + `.sha256`
- Halaman informasi & tautan: https://apkaja.com/apk/jadwal-sholat/

Verifikasi file setelah diunduh:

```bash
sha256sum apkaja-sholat-1.0.0.apk
```

Bandingkan dengan isi `apkaja-sholat-1.0.0.apk.sha256` di halaman rilis.

## Kompatibilitas

| | |
|---|---|
| Paket | `com.apkaja.sholat` |
| Versi | 1.0.0 (versionCode 1) |
| Android minimal | 7.0 (API 24) |
| Target SDK | 35 (Android 15) |
| Lisensi | MIT |
| Izin | tidak ada |
| Ukuran APK | lihat aset rilis |

## Privasi

Semua pengaturan (kota pilihan) disimpan lokal memakai `SharedPreferences`. Aplikasi tidak punya izin apa pun — tidak ada internet, tidak ada GPS, tidak ada akses lokasi.

## Struktur proyek

```
AndroidManifest.xml          manifest
app.json                     metadata build (versionCode/versionName/minSdk/targetSdk)
res/values/strings.xml       nama aplikasi
res/mipmap-*/ic_launcher.png ikon peluncur
src/com/apkaja/sholat/MainActivity.java
```

Aplikasi ini ditulis dengan **Java 8 murni + Android framework** (tanpa AndroidX, tanpa Gradle) agar mudah diaudit dan APK-nya kecil. UI disusun programatik di `MainActivity.java`.

## Cara build

Prasyarat: JDK 17, Android SDK build-tools 35.0.0 + platform `android-35`. Skrip yang dipakai APK Aja ada di `tools/build_apk.py` (aapt2 → javac → d8 → zipalign → apksigner):

```bash
python build_apk.py path/ke/proyek-ini
# hasil: dist/sholat-1.0.0.apk + dist/sholat-1.0.0.apk.sha256
```

APK publik ditandatangani dengan kunci rilis APK Aja (bukan kunci debug). Jika kamu build sendiri, tanda tangan akan berbeda sehingga harus uninstall dulu sebelum memasang build lain.

## English

**Offline Prayer Times (Jadwal Sholat)** — offline Android app for Indonesia: 70+ cities built in, Kemenag RI angles (Fajr 20°, Isha 18°), live countdown to next prayer, monthly timetable, Hijri date (estimate). No ads, no permissions, no internet, no GPS. MIT.

## Lisensi

[MIT](LICENSE) © 2026 APK Aja (apkaja.com)
