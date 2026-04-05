package com.evan.appium.tests;

import com.evan.appium.pages.LoginPage;
import com.evan.appium.pages.ProductsPage;
import com.evan.appium.utils.AppReset;
import com.evan.appium.utils.BaseTest;
import com.evan.appium.utils.WaitUtils;   // <-- ditambahkan
import org.openqa.selenium.By;           // <-- ditambahkan
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

/**
 * SortProductTest - Test class untuk fitur Sorting Produk.
 *
 * Test Cases:
 * ✅ TC-SORT-01: Sort harga Termurah ke Termahal
 * ✅ TC-SORT-02: Sort harga Termahal ke Termurah
 * ❌ TC-SORT-03: Verifikasi sort tidak terbalik (negative edge case)
 *
 * Setiap test di-reset ke halaman Products via @BeforeMethod.
 */
public class SortProductTest extends BaseTest {

    private LoginPage    loginPage;
    private ProductsPage productsPage;

    // <-- ditambahkan
    private final By productList =
            By.xpath("//*[@content-desc='test-Item']");

    // ============================================================
    // Reset & Login sebelum SETIAP test method
    // ============================================================
    @BeforeMethod(alwaysRun = true)
    public void resetAndLogin() {
        System.out.println("\n[SortProductTest] Reset app dan login ulang...");

        // Step 1: Restart app ke halaman Login
        AppReset.restartApp();

        // Step 2: Inisialisasi page objects
        loginPage    = new LoginPage();
        productsPage = new ProductsPage();

        // Step 3: Login dengan kredensial valid
        loginPage.login("standard_user", "secret_sauce");

        // Step 4: Verifikasi sudah di halaman Products
        Assert.assertTrue(productsPage.isOnProductsPage(),
                "Gagal masuk ke halaman Products sebelum test sort.");

        System.out.println("[SortProductTest] Berhasil login. Siap untuk test sorting.");
    }

    // ============================================================
    // TC-SORT-01: Sort Termurah ke Termahal
    // ============================================================
    @Test(priority = 1, description = "TC-SORT-01: Sort produk Termurah ke Termahal")
    public void testSortByPriceLowToHigh() {
        System.out.println("\n--- TC-SORT-01: Sort Termurah → Termahal ---");

        // Step 1: Klik sort dan pilih Low to High
        productsPage.sortByPriceLowToHigh();
        WaitUtils.waitForVisibility(productList); // <-- diedit
        WaitUtils.sleep(3000);

        // Step 2: Ambil harga dan verifikasi urutan
        List<Double> prices = productsPage.getAllProductPrices();
        Assert.assertFalse(prices.isEmpty(), "Tidak ada produk tampil setelah sorting.");

        Assert.assertTrue(productsPage.isPriceSortedLowToHigh(),
                "Produk harus tampil dari termurah ke termahal. Urutan: " + prices);

        System.out.println("✅ TC-SORT-01 PASSED: " + prices);
    }

    // ============================================================
    // TC-SORT-02: Sort Termahal ke Termurah
    // ============================================================
    @Test(priority = 2, description = "TC-SORT-02: Sort produk Termahal ke Termurah")
    public void testSortByPriceHighToLow() {
        System.out.println("\n--- TC-SORT-02: Sort Termahal → Termurah ---");

        // Step 1: Klik sort dan pilih High to Low
        productsPage.sortByPriceHighToLow();
        WaitUtils.waitForVisibility(productList); // <-- diedit
        WaitUtils.sleep(3000);

        // Step 2: Ambil harga dan verifikasi urutan
        List<Double> prices = productsPage.getAllProductPrices();
        Assert.assertFalse(prices.isEmpty(), "Tidak ada produk tampil setelah sorting.");

        Assert.assertTrue(productsPage.isPriceSortedHighToLow(),
                "Produk harus tampil dari termahal ke termurah. Urutan: " + prices);

        System.out.println("✅ TC-SORT-02 PASSED: " + prices);
    }

    // ============================================================
    // TC-SORT-03: Verifikasi Sort Tidak Terbalik (Negative)
    // ============================================================
    @Test(priority = 3, description = "TC-SORT-03 [NEGATIVE]: Sort Low→High tidak terbalik")
    public void testSortLowToHighIsNotReversed() {
        System.out.println("\n--- TC-SORT-03 [NEGATIVE]: Verifikasi sort tidak terbalik ---");

        // Step 1: Sort Low to High
        productsPage.sortByPriceLowToHigh();
        WaitUtils.waitForVisibility(productList); // <-- diedit
        WaitUtils.sleep(3000);
        // Step 2: Ambil harga pertama dan terakhir
        List<Double> prices = productsPage.getAllProductPrices();
        Assert.assertTrue(prices.size() >= 2, "Butuh minimal 2 produk.");

        double firstPrice = prices.get(0);
        double lastPrice  = prices.get(prices.size() - 1);

        // Step 3: Harga pertama tidak boleh lebih besar dari harga terakhir
        Assert.assertFalse(firstPrice > lastPrice,
                "Sort terbalik! Harga pertama ($" + firstPrice + ") > terakhir ($" + lastPrice + ")");

        System.out.println("✅ TC-SORT-03 PASSED: $" + firstPrice + " ≤ $" + lastPrice);
    }
}