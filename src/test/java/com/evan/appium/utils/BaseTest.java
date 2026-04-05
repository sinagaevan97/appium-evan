package com.evan.appium.utils;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

/**
 * BaseTest - Kelas induk untuk semua test class.
 *
 * Menyediakan:
 * - Setup driver sebelum suite test berjalan (@BeforeSuite)
 * - Teardown driver setelah suite test selesai (@AfterSuite)
 * - Semua test class harus meng-extend class ini
 */
public class BaseTest {

    /**
     * Setup sebelum seluruh suite test dimulai.
     * Menginisialisasi AndroidDriver melalui DriverManager.
     */
    @BeforeSuite(alwaysRun = true)
    public void setUp() {
        System.out.println("========================================");
        System.out.println("  Memulai Suite Test Swag Labs Android  ");
        System.out.println("========================================");

        // Inisialisasi driver Appium sebelum test berjalan
        DriverManager.initDriver();

        System.out.println("[BaseTest] Setup selesai. Driver siap digunakan.");
    }

    /**
     * Teardown setelah seluruh suite test selesai.
     * Menutup driver dan membebaskan resource.
     */
    @AfterSuite(alwaysRun = true)
    public void tearDown() {
        System.out.println("========================================");
        System.out.println("  Suite Test Selesai. Menutup Driver... ");
        System.out.println("========================================");

        // Tutup driver Appium setelah semua test selesai
        DriverManager.quitDriver();

        System.out.println("[BaseTest] Teardown selesai.");
    }
}
