package com.evan.appium.utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * DriverManager - Mengelola inisialisasi dan lifecycle AndroidDriver.
 *
 * Class ini bertanggung jawab untuk:
 * - Membuat instance AndroidDriver dengan konfigurasi Appium
 * - Menyimpan driver per thread (untuk parallel execution)
 * - Menutup driver setelah test selesai
 */
public class DriverManager {

    // ============================================================
    // ThreadLocal memastikan setiap thread punya driver sendiri
    // (penting untuk parallel test execution)
    // ============================================================
    private static final ThreadLocal<AndroidDriver> driverThreadLocal = new ThreadLocal<>();

    // ============================================================
    // Konfigurasi koneksi ke Appium Server
    // ============================================================
    private static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723";

    // ============================================================
    // Konfigurasi perangkat Android target
    // Sesuaikan nilai-nilai ini dengan perangkat / emulator Anda
    // ============================================================
    private static final String DEVICE_NAME        = "emulator-5554";
    private static final String PLATFORM_VERSION   = "12.0";
    private static final String APP_PACKAGE        = "com.swaglabsmobileapp";
    private static final String APP_ACTIVITY       = "com.swaglabsmobileapp.MainActivity";

    /**
     * Menginisialisasi AndroidDriver dan menyimpannya ke ThreadLocal.
     * Dipanggil sekali sebelum suite test berjalan.
     */
    public static void initDriver() {
        // --- Step 1: Konfigurasi kapabilitas driver ---
        UiAutomator2Options options = new UiAutomator2Options();

        // Nama perangkat yang akan digunakan
        options.setDeviceName(DEVICE_NAME);

        // Versi platform Android
        options.setPlatformVersion(PLATFORM_VERSION);

        // Package aplikasi yang akan ditest
        options.setAppPackage(APP_PACKAGE);

        // Activity pertama yang dibuka saat aplikasi dijalankan
        options.setAppActivity(APP_ACTIVITY);

        // Tidak perlu reset state aplikasi setiap test (lebih cepat)
        options.setNoReset(false);

        // Timeout untuk menemukan element (dalam detik)
        options.setNewCommandTimeout(Duration.ofSeconds(60));

        // Otomatis grant izin yang diminta aplikasi
        options.setAutoGrantPermissions(true);

        try {
            // --- Step 2: Membuat koneksi ke Appium Server ---
            URL appiumServerUrl = new URL(APPIUM_SERVER_URL);
            AndroidDriver driver = new AndroidDriver(appiumServerUrl, options);

            // --- Step 3: Konfigurasi implicit wait global ---
            // Driver akan menunggu maksimal 10 detik sebelum element tidak ditemukan
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // --- Step 4: Simpan driver ke ThreadLocal ---
            driverThreadLocal.set(driver);

            System.out.println("[DriverManager] Driver berhasil diinisialisasi.");

        } catch (MalformedURLException e) {
            throw new RuntimeException("[DriverManager] URL Appium Server tidak valid: " + APPIUM_SERVER_URL, e);
        }
    }

    /**
     * Mengambil instance driver yang sudah diinisialisasi.
     * Dipanggil dari setiap Page Object atau Test class.
     *
     * @return AndroidDriver yang aktif untuk thread saat ini
     */
    public static AndroidDriver getDriver() {
        AndroidDriver driver = driverThreadLocal.get();
        if (driver == null) {
            throw new IllegalStateException("[DriverManager] Driver belum diinisialisasi. Panggil initDriver() terlebih dahulu.");
        }
        return driver;
    }

    /**
     * Menutup sesi Appium dan membersihkan ThreadLocal.
     * Dipanggil setelah semua test selesai untuk membebaskan resource.
     */
    public static void quitDriver() {
        AndroidDriver driver = driverThreadLocal.get();
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove();
            System.out.println("[DriverManager] Driver berhasil ditutup.");
        }
    }
}
