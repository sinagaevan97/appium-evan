# 🤖 Swag Labs Android - Automation Testing
> **Project Automation Testing** | Appium + TestNG | Package: `com.evan.appium`

---

## 📋 Daftar Isi
- [Deskripsi Proyek](#deskripsi-proyek)
- [Dokumen SIT (Google Spreadsheet)](#dokumen-sit)
- [Struktur Proyek](#struktur-proyek)
- [Test Cases](#test-cases)
- [Prasyarat](#prasyarat)
- [Cara Menjalankan](#cara-menjalankan)
- [Konfigurasi Perangkat](#konfigurasi-perangkat)

---

## 📖 Deskripsi Proyek

Proyek ini adalah automation testing untuk aplikasi **Swag Labs Android** menggunakan:
- **Appium** - Framework otomasi mobile
- **TestNG** - Framework testing
- **Maven** - Build tool & dependency management
- **Page Object Model (POM)** - Pola desain test

### Fitur yang Diuji:
| Fitur | Jumlah TC | Positive | Negative |
|-------|-----------|----------|----------|
| Login | 4 | 1 | 3 |
| Sort Product (Termurah/Termahal) | 3 | 2 | 1 |
| Add to Cart → Checkout | 4 | 3 | 1 |
| **Total** | **11** | **6** | **5** |

---

## 📊 Dokumen SIT

> **System Integration Testing (SIT) - Google Spreadsheet**
>
> 🔗 **[Lihat Spreadsheet SIT Test Cases](https://docs.google.com/spreadsheets/d/YOUR_SPREADSHEET_ID_HERE/edit?usp=sharing)**
>
> *(Ganti link di atas dengan link Google Spreadsheet SIT Anda)*

Spreadsheet berisi:
- Daftar lengkap semua test case
- Status hasil test (PASS / FAIL)
- Catatan bug / defect yang ditemukan
- Screenshot hasil test

---

## 📁 Struktur Proyek

```
com.evan.appium/
├── pom.xml                                          # Maven dependencies
├── README.md                                        # Dokumentasi proyek
└── src/
    └── test/
        ├── java/
        │   └── com/evan/appium/
        │       ├── pages/                           # Page Object Model
        │       │   ├── LoginPage.java               # Halaman Login
        │       │   ├── ProductsPage.java            # Halaman Produk & Sort
        │       │   ├── CartPage.java                # Halaman Cart
        │       │   └── CheckoutPage.java            # Halaman Checkout
        │       ├── tests/                           # Test Classes
        │       │   ├── LoginTest.java               # Test Login
        │       │   ├── SortProductTest.java         # Test Sort Produk
        │       │   └── CartCheckoutTest.java        # Test Cart & Checkout
        │       └── utils/                           # Utility Classes
        │           ├── BaseTest.java                # Base class dengan setup/teardown
        │           ├── DriverManager.java           # Manajemen Appium driver
        │           └── WaitUtils.java               # Helper explicit wait
        └── resources/
            └── testng.xml                           # Konfigurasi suite TestNG
```

---

## 🧪 Test Cases

### 1️⃣ Login Feature

| ID | Nama Test | Tipe | Expected Result |
|----|-----------|------|-----------------|
| TC-LOGIN-01 | Login dengan kredensial valid | ✅ Positive | Halaman Products tampil |
| TC-LOGIN-02 | Login dengan password salah | ❌ Negative | Pesan error muncul |
| TC-LOGIN-03 | Login dengan username kosong | ❌ Negative | Validasi error muncul |
| TC-LOGIN-04 | Login dengan akun terkunci | ❌ Negative | Pesan error akun terkunci |

### 2️⃣ Sort Product Feature

| ID | Nama Test | Tipe | Expected Result |
|----|-----------|------|-----------------|
| TC-SORT-01 | Sort harga Termurah → Termahal | ✅ Positive | Harga ascending (naik) |
| TC-SORT-02 | Sort harga Termahal → Termurah | ✅ Positive | Harga descending (turun) |
| TC-SORT-03 | Verifikasi sort tidak terbalik | ❌ Negative | Low→High tidak = High→Low |

### 3️⃣ Cart & Checkout Feature

| ID | Nama Test | Tipe | Expected Result |
|----|-----------|------|-----------------|
| TC-CART-01 | Add 1 produk ke cart | ✅ Positive | Cart berisi 1 item |
| TC-CART-02 | Add beberapa produk ke cart | ✅ Positive | Cart berisi 2 item |
| TC-CART-03 | Full checkout flow | ✅ Positive | "CHECKOUT: COMPLETE!" tampil |
| TC-CART-04 | Checkout tanpa info pengiriman | ❌ Negative | Error validasi muncul |

---

## ⚙️ Prasyarat

Sebelum menjalankan test, pastikan sudah terinstall:

| Tools | Versi | Link |
|-------|-------|------|
| Java JDK | 11+ | https://adoptium.net |
| Maven | 3.8+ | https://maven.apache.org |
| Node.js | 16+ | https://nodejs.org |
| Appium | 2.x | `npm install -g appium` |
| Appium UIAutomator2 Driver | Latest | `appium driver install uiautomator2` |
| Android Studio + SDK | Latest | https://developer.android.com |
| VS Code | Latest | https://code.visualstudio.com |

### VS Code Extensions yang Disarankan:
- **Extension Pack for Java** (Microsoft)
- **Test Runner for Java** (Microsoft)
- **Maven for Java** (Microsoft)

---

## 🚀 Cara Menjalankan

### 1. Clone / Buka Proyek di VS Code
```bash
# Buka folder proyek di VS Code
code com.evan.appium/
```

### 2. Jalankan Appium Server
```bash
# Jalankan Appium Server (di terminal terpisah)
appium server --port 4723
```

### 3. Siapkan Perangkat Android
```bash
# Cek perangkat yang terdeteksi
adb devices

# Atau jalankan emulator
emulator -avd Pixel_4_API_30
```

### 4. Jalankan Semua Test
```bash
# Via Maven
mvn test

# Atau jalankan suite spesifik
mvn test -Dsurefire.suiteXmlFiles=src/test/resources/testng.xml
```

### 5. Jalankan Test Spesifik
```bash
# Hanya Login Test
mvn test -Dtest=LoginTest

# Hanya Sort Test
mvn test -Dtest=SortProductTest

# Hanya Cart & Checkout Test
mvn test -Dtest=CartCheckoutTest
```

### 6. Menjalankan dari VS Code
1. Buka file test (contoh: `LoginTest.java`)
2. Klik ikon ▶️ di sebelah method test
3. Atau klik kanan → **Run Test**

---

## 📱 Konfigurasi Perangkat

Edit file `DriverManager.java` dan sesuaikan nilai berikut:

```java
// Ganti dengan nama device/emulator Anda
private static final String DEVICE_NAME      = "Android Emulator";

// Ganti dengan versi Android perangkat Anda
private static final String PLATFORM_VERSION = "11.0";

// Package & Activity aplikasi Swag Labs (tidak perlu diubah)
private static final String APP_PACKAGE      = "com.swaglabsmobileapp";
private static final String APP_ACTIVITY     = "com.swaglabsmobileapp.MainActivity";
```

### Cara Cek Device Name:
```bash
adb devices -l
```

### Cara Cek Android Version:
```bash
adb shell getprop ro.build.version.release
```

---

## 🏗️ Arsitektur Proyek

```
Test Class (LoginTest, SortProductTest, CartCheckoutTest)
        ↓ extends
    BaseTest (setup & teardown dengan @BeforeSuite/@AfterSuite)
        ↓ uses
  Page Objects (LoginPage, ProductsPage, CartPage, CheckoutPage)
        ↓ uses
  DriverManager (mengelola AndroidDriver)
  WaitUtils     (explicit wait helper)
        ↓ connects to
  Appium Server → Android Device / Emulator
```

---

## 📦 Dependency Utama

```xml
<!-- Appium Java Client -->
io.appium:java-client:8.6.0

<!-- TestNG -->
org.testng:testng:7.8.0

<!-- Selenium WebDriver -->
org.seleniumhq.selenium:selenium-java:4.15.0

<!-- ExtentReports (laporan) -->
com.aventstack:extentreports:5.1.1
```

---

## 👨‍💻 Dibuat oleh

**Evan** | Automation QA Engineer
Package: `com.evan.appium`
