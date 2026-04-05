package com.evan.appium.tests;

import com.evan.appium.pages.LoginPage;
import com.evan.appium.utils.AppReset;
import com.evan.appium.utils.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * LoginTest - Test class untuk fitur Login Swag Labs Android.
 *
 * Test Cases:
 * ✅ TC-LOGIN-01: Login dengan kredensial valid (positive)
 * ❌ TC-LOGIN-02: Login dengan password salah (negative)
 * ❌ TC-LOGIN-03: Login dengan username kosong (negative)
 * ❌ TC-LOGIN-04: Login dengan akun yang dikunci/locked (negative)
 */
public class LoginTest extends BaseTest {

    // Kredensial valid
    private static final String VALID_USERNAME   = "standard_user";
    private static final String VALID_PASSWORD   = "secret_sauce";

    // Kredensial tidak valid
    private static final String INVALID_PASSWORD = "wrong_password";
    private static final String LOCKED_USERNAME  = "locked_out_user";

    // Page Object
    private LoginPage loginPage;

    // ============================================================
    // Reset app ke halaman Login sebelum SETIAP test method
    // Ini memastikan setiap test selalu mulai dari kondisi bersih
    // ============================================================
    @BeforeMethod(alwaysRun = true)
    public void resetToLoginPage() {
        System.out.println("\n[LoginTest] Reset app ke halaman Login...");

        // Restart app sepenuhnya agar selalu mulai dari halaman Login
        AppReset.restartApp();

        // Inisialisasi Page Object setelah app siap
        loginPage = new LoginPage();
    }

    // ============================================================
    // TC-LOGIN-01: Login Berhasil (Positive Test)
    // ============================================================

    /**
     * TC-LOGIN-01: Verifikasi login berhasil dengan kredensial yang valid.
     *
     * Pre-condition : App di halaman Login
     * Steps         : 1. Masukkan username valid
     *                 2. Masukkan password valid
     *                 3. Tekan tombol LOGIN
     * Expected      : Halaman Products muncul
     */
    @Test(priority = 1, description = "TC-LOGIN-01: Login berhasil dengan kredensial valid")
    public void testLoginSuccess() {
        System.out.println("\n--- TC-LOGIN-01: Login dengan kredensial valid ---");

        // Step 1: Login dengan kredensial valid
        loginPage.login(VALID_USERNAME, VALID_PASSWORD);

        // Step 2: Verifikasi halaman Products tampil
        Assert.assertTrue(loginPage.isLoginSuccessful(),
                "Login seharusnya berhasil tetapi halaman Products tidak tampil.");

        System.out.println("✅ TC-LOGIN-01 PASSED: Login berhasil.");
    }

    // ============================================================
    // TC-LOGIN-02: Login dengan Password Salah (Negative Test)
    // ============================================================

    /**
     * TC-LOGIN-02: Verifikasi pesan error saat password salah.
     *
     * Pre-condition : App di halaman Login (di-reset oleh @BeforeMethod)
     * Steps         : 1. Masukkan username valid
     *                 2. Masukkan password SALAH
     *                 3. Tekan tombol LOGIN
     * Expected      : Pesan error muncul, tetap di halaman Login
     */
    @Test(priority = 2, description = "TC-LOGIN-02 [NEGATIVE]: Login gagal dengan password salah")
    public void testLoginWithWrongPassword() {
        System.out.println("\n--- TC-LOGIN-02 [NEGATIVE]: Login dengan password salah ---");

        // Step 1: Login dengan password yang salah
        loginPage.login(VALID_USERNAME, INVALID_PASSWORD);

        // Step 2: Verifikasi pesan error muncul
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Seharusnya ada pesan error ketika password salah.");

        System.out.println("✅ TC-LOGIN-02 PASSED: Pesan error muncul saat password salah.");
    }

    // ============================================================
    // TC-LOGIN-03: Login dengan Username Kosong (Negative Test)
    // ============================================================

    /**
     * TC-LOGIN-03: Verifikasi validasi saat username tidak diisi.
     *
     * Pre-condition : App di halaman Login (di-reset oleh @BeforeMethod)
     * Steps         : 1. Kosongkan field username
     *                 2. Isi password valid
     *                 3. Tekan tombol LOGIN
     * Expected      : Pesan error validasi muncul
     */
    @Test(priority = 3, description = "TC-LOGIN-03 [NEGATIVE]: Login gagal dengan username kosong")
    public void testLoginWithEmptyUsername() {
        System.out.println("\n--- TC-LOGIN-03 [NEGATIVE]: Login dengan username kosong ---");

        // Step 1: Login tanpa username
        loginPage.login("", VALID_PASSWORD);

        // Step 2: Verifikasi error muncul
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Seharusnya ada pesan error ketika username dikosongkan.");

        System.out.println("✅ TC-LOGIN-03 PASSED: Validasi username kosong bekerja.");
    }

    // ============================================================
    // TC-LOGIN-04: Login dengan Akun Terkunci (Negative Test)
    // ============================================================

    /**
     * TC-LOGIN-04: Verifikasi pesan error untuk akun yang dikunci.
     *
     * Pre-condition : App di halaman Login (di-reset oleh @BeforeMethod)
     * Steps         : 1. Masukkan username akun terkunci
     *                 2. Masukkan password valid
     *                 3. Tekan tombol LOGIN
     * Expected      : Pesan error akun terkunci muncul
     */
    @Test(priority = 4, description = "TC-LOGIN-04 [NEGATIVE]: Login gagal dengan akun terkunci")
    public void testLoginWithLockedAccount() {
        System.out.println("\n--- TC-LOGIN-04 [NEGATIVE]: Login dengan akun terkunci ---");

        // Step 1: Login dengan akun terkunci
        loginPage.login(LOCKED_USERNAME, VALID_PASSWORD);

        // Step 2: Verifikasi error muncul
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Seharusnya ada pesan error ketika login dengan akun terkunci.");

        System.out.println("✅ TC-LOGIN-04 PASSED: Pesan error muncul untuk akun terkunci.");
    }
}
