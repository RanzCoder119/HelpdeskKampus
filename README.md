<div align="center">

# 🎓 HelpdeskKampus
### Aplikasi Android Layanan Tiket & Bantuan Kampus
**Java + XML · 4 Activity + 3 Fragment · Bottom Navigation**

![Java](https://img.shields.io/badge/Java-11%2B-orange?style=flat-square&logo=openjdk&logoColor=white)
![Android](https://img.shields.io/badge/Android-API%2024%2B%20%7C%2034-3DDC84?style=flat-square&logo=android&logoColor=white)
![AGP](https://img.shields.io/badge/AGP-8.7.3-087fa4?style=flat-square)
![Gradle](https://img.shields.io/badge/Gradle-8.11.1-02303A?style=flat-square&logo=gradle&logoColor=white)
![Material Design](https://img.shields.io/badge/UI-Material%20Design-7570D3?style=flat-square)
![Status](https://img.shields.io/badge/Status-Selesai-brightgreen?style=flat-square)

**Tugas UTS — Pemrograman Bergerak (IF702)** · Universitas Siber Asia (UNSIA)

</div>

---

## 👤 Student Information

- **Name:** Ranu Ratmaja
- **NIM:** 230401010104
- **University:** UNSIA - Universitas Siber Asia
- **Prodi:** PJJ - S1 Informatika
- **Class:** IF702 Pemrograman Bergerak
- **Dosen Pengampu:** Andi Asvin M. Suradi, S.Kom., M.T.

---

## 📖 Tentang Aplikasi Ini

**HelpdeskKampus** adalah aplikasi Android sederhana dengan studi kasus *Layanan Tiket & Bantuan Kampus* terpadu. Aplikasi ini dibangun menggunakan **Java + XML** dengan desain antarmuka bergaya Material Design — header gradient navy akademik, kartu putih membulat, ikon berwarna, dan pill badge status.

Aplikasi memenuhi seluruh rubrik UTS: **SplashScreen** 3 detik, navigasi dua arah **Login ↔ Register**, form login dengan **Spinner** status (Admin/User), **Dashboard** dengan nama & status pengguna yang selalu tampil, **3 menu bawah berbasis Fragment** (Beranda, Tiket, Profil) dengan hak akses berbeda, serta **Logout** dengan dialog konfirmasi.

---

## ✨ Fitur & Pemetaan Rubrik UTS

| Bobot | Komponen | Implementasi | Berkas |
| :---: | :--- | :--- | :--- |
| 10% | **SplashScreen** 3 detik | Logo kampus, nama aplikasi, tagline, ProgressBar dengan efek gradient | `SplashScreenActivity.java`, `activity_splash_screen.xml` |
| 10% | **Login ↔ Register** | Tautan dua arah *Buat di sini* / *Masuk di sini*; tombol **Register tanpa aksi** (sesuai soal) | `LoginActivity.java`, `RegisterActivity.java` |
| 15% | **Form Login + Spinner** | Username, password, dan Spinner status (Admin / User) dengan validasi kredensial | `LoginActivity.java`, `activity_login.xml` |
| 60% | **Dashboard + 3 Fragment** | Nama & status selalu tampil di header; Bottom Navigation: **Beranda**, **Tiket**, **Profil** dengan hak akses Admin vs User | `DashboardActivity.java`, `fragment/*.java` |
| 5% | **Logout** | Dialog konfirmasi, back stack dibersihkan (`NEW_TASK \| CLEAR_TASK`) | `DashboardActivity.java` |

### 🎨 Desain Antarmuka (v2 — UI Redesign)

- **Header gradient navy** (dark → light) di Splash, Login, Register, dan Dashboard
- **Kartu form melayang** putih dengan sudut membulat 16dp yang menimpa header
- **Grid fitur 2×3** dengan ikon vector berwarna (biru, hijau, ungu, oranye, merah, teal)
- **Pill badge** status Admin/User dengan warna berbeda (biru vs amber)
- **Kartu tiket** dengan badge status *Diproses* / *Menunggu Verifikasi* berwarna
- **Input field** dengan state focused (garis tepi navy menebal saat aktif)
- **Ikon pada field** (user, kunci), **tombol mata** tampil/sembunyikan password, dan Spinner dengan petunjuk *Pilih status*

---

## 🔑 Akun Demo

| Status | Username | Password | Hak Akses |
| :--- | :--- | :--- | :--- |
| **Admin** | `admin` | `admin123` | Akses penuh: 6 fitur Beranda, semua tiket + tombol kelola |
| **User** | `mahasiswa` | `user123` | Akses terbatas: 3 fitur Beranda, tiket pribadi saja |

> ⚠️ Status pada Spinner harus sesuai akun — misal `admin` + status *User* akan **ditolak**.

---

## 🏗️ Struktur Proyek

```text
HelpdeskKampus/
├── README.md
├── build.gradle / settings.gradle / gradle.properties
├── gradlew / gradlew.bat
├── gradle/wrapper/ (Gradle 8.11.1)
└── app/
    ├── build.gradle
    └── src/
        ├── androidTest/.../LoginFlowTest.java      ← uji Espresso (5 skenario)
        └── main/
            ├── AndroidManifest.xml
            ├── java/id/ac/unsia/helpdeskkampus/
            │   ├── SplashScreenActivity.java
            │   ├── LoginActivity.java
            │   ├── RegisterActivity.java
            │   ├── DashboardActivity.java
            │   └── fragment/
            │       ├── BerandaFragment.java
            │       ├── TiketFragment.java
            │       └── ProfilFragment.java
            └── res/
                ├── drawable/     (gradient, ikon, badge, button)
                ├── layout/      (7 layout XML)
                ├── menu/        (bottom_nav_menu.xml)
                ├── color/       (selector warna bottom nav)
                └── values/      (colors, strings, themes)
```

---

## ⚙️ Konfigurasi Build

| Komponen | Versi |
| :--- | :--- |
| Android Gradle Plugin | **8.7.3** |
| Gradle Wrapper | **8.11.1** (disertakan) |
| JDK | **17 atau 21** (bawaan Android Studio) |
| `compileSdk` / `targetSdk` | **34** (Android 14) |
| `minSdk` | **24** (Android 7.0+) |
| Java Compatibility | **VERSION_11** |

**Dependensi:** `appcompat:1.6.1` · `material:1.11.0` · `constraintlayout:2.1.4` · Espresso `3.5.1`

---

## 🚀 Cara Menjalankan

1. **Clone** repository ini, lalu buka Android Studio → **Open** → pilih folder `HelpdeskKampus`.
2. Tunggu **Gradle Sync** selesai (butuh internet saat pertama kali).
3. Siapkan perangkat uji: emulator AVD (API 34) atau HP fisik dengan **USB Debugging**.
4. Pilih konfigurasi `app`, klik **Run ▶** (`Shift + F10`).

### 🧪 Menjalankan Uji Espresso

`app/src/androidTest/.../LoginFlowTest.java` berisi 5 skenario uji otomatis:

1. ✅ Login Admin → nama & status tampil di Dashboard
2. ✅ Login User → fitur Admin disembunyikan
3. ✅ Status salah → tetap di halaman Login
3b. ✅ Status belum dipilih ("Pilih status") → ditolak
4. ✅ Tombol Register → tidak melakukan apa pun

Klik kanan file → **Run 'LoginFlowTest'** saat emulator/HP tersambung.

---

## 🎬 Skenario Demo Video

1. SplashScreen tampil 3 detik → otomatis pindah ke Login
2. Klik *Buat di sini* → halaman Register → tekan tombol Register (tanpa aksi) → *Masuk di sini*
3. Login `admin / admin123` + status **Admin** → Dashboard akses penuh (6 fitur Beranda, semua tiket)
4. Logout → konfirmasi dialog → kembali ke Login
5. Login `mahasiswa / user123` + status **User** → Dashboard akses terbatas (3 fitur, catatan amber)

---

## 📚 Referensi

- [Android Developer Fundamentals Course (Java)](https://developers.google.com/training/courses/android-fundamentals?hl=id)
- [Android Studio Official Download](https://developer.android.com/studio)
- Materi kuliah *Pemrograman Bergerak (IF702)* — Universitas Siber Asia

---

<div align="center">

**© 2026 Ranu Ratmaja · PJJ Informatika · Universitas Siber Asia**

</div>
