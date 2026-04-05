package com.evan.appium.pages;

import com.evan.appium.utils.DriverManager;
import com.evan.appium.utils.WaitUtils;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/**
 * LoginPage - Page Object Model untuk halaman Login Swag Labs.
 *
 * Berisi semua locator dan aksi yang tersedia pada halaman login.
 * Mengikuti pola Page Object Model (POM) untuk maintainability.
 */
public class LoginPage {

    // ============================================================
    // Locator Element - Halaman Login
    // Resource ID diambil dari inspeksi UI menggunakan Appium Inspector
    // ============================================================

    /** Field input username - pakai resource-id sebagai locator utama */
    private final By usernameField = By.xpath(
        "//*[@resource-id='com.swaglabsmobileapp:id/test-Username'] | " +
        "//*[@content-desc='test-Username'] | " +
        "//android.widget.EditText[1]"
    );

    /** Field input password - pakai resource-id sebagai locator utama */
    private final By passwordField = By.xpath(
        "//*[@resource-id='com.swaglabsmobileapp:id/test-Password'] | " +
        "//*[@content-desc='test-Password'] | " +
        "//android.widget.EditText[2]"
    );

    /** Tombol LOGIN - coba beberapa variasi teks & content-desc */
    private final By loginButton = By.xpath(
        "//*[@content-desc='test-LOGIN'] | " +
        "//android.widget.TextView[@text='LOGIN'] | " +
        "//*[@text='LOGIN']"
    );

    /** Pesan error yang muncul saat login gagal */
    private final By errorMessage = By.xpath(
        "//*[contains(@text,'do not match') or contains(@text,'locked out') or contains(@text,'Username and password')]"
    );

    /** Container pesan error (untuk validasi error muncul) */
    private final By errorContainer = By.xpath(
        "//*[@content-desc='test-Error message'] | " +
        "//*[contains(@text,'do not match') or contains(@text,'locked out') or contains(@text,'required')]"
    );

    /** Judul halaman setelah login berhasil (Products header) */
    private final By productsTitle = By.xpath(
        "//android.widget.TextView[@text='PRODUCTS'] | " +
        "//*[@content-desc='test-PRODUCTS']"
    );

    // ============================================================
    // Actions - Aksi yang dapat dilakukan pada halaman Login
    // ============================================================

    /**
     * Mengetikkan username pada field username.
     *
     * @param username Username yang akan dimasukkan
     */
    public void enterUsername(String username) {
        // Tunggu hingga field username visible
        WebElement usernameEl = WaitUtils.waitForClickability(usernameField);

        // Bersihkan field sebelum mengetik (hindari teks lama menempel)
        usernameEl.clear();

        // Masukkan username
        usernameEl.sendKeys(username);
        System.out.println("[LoginPage] Username dimasukkan: " + username);
    }

    /**
     * Mengetikkan password pada field password.
     *
     * @param password Password yang akan dimasukkan
     */
    public void enterPassword(String password) {
        // Tunggu hingga field password visible
        WebElement passwordEl = WaitUtils.waitForClickability(passwordField);

        // Bersihkan field sebelum mengetik
        passwordEl.clear();

        // Masukkan password
        passwordEl.sendKeys(password);
        System.out.println("[LoginPage] Password dimasukkan.");
    }

    /**
     * Menekan tombol LOGIN.
     */
    public void clickLoginButton() {
        // Tunggu hingga tombol LOGIN bisa diklik
        WaitUtils.waitForClickability(loginButton).click();
        System.out.println("[LoginPage] Tombol LOGIN ditekan.");
    }

    /**
     * Method gabungan: melakukan login lengkap dengan username dan password.
     *
     * @param username Username akun
     * @param password Password akun
     */
    public void login(String username, String password) {
        // Step 1: Masukkan username
        enterUsername(username);

        // Step 2: Masukkan password
        enterPassword(password);

        // Step 3: Tekan tombol login
        clickLoginButton();
    }

    /**
     * Memeriksa apakah halaman produk tampil (login berhasil).
     *
     * @return true jika judul "PRODUCTS" terlihat
     */
    public boolean isLoginSuccessful() {
        try {
            // Cek apakah halaman produk muncul setelah login
            WebElement title = WaitUtils.waitForVisibility(productsTitle);
            return title.isDisplayed();
        } catch (Exception e) {
            System.out.println("[LoginPage] Login gagal - halaman produk tidak muncul.");
            return false;
        }
    }

    /**
     * Memeriksa apakah pesan error login muncul.
     *
     * @return true jika container error terlihat
     */
    public boolean isErrorMessageDisplayed() {
        try {
            // Cek apakah container pesan error muncul
            WebElement errorEl = WaitUtils.waitForVisibility(errorContainer);
            return errorEl.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Mengambil teks dari pesan error yang ditampilkan.
     *
     * @return String teks pesan error, atau string kosong jika tidak ada
     */
    public String getErrorMessageText() {
        try {
            return WaitUtils.waitForVisibility(errorMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }
}
