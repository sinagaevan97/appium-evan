package com.evan.appium.tests;

import com.evan.appium.pages.CartPage;
import com.evan.appium.pages.CheckoutPage;
import com.evan.appium.pages.LoginPage;
import com.evan.appium.pages.ProductsPage;
import com.evan.appium.utils.AppReset;
import com.evan.appium.utils.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * CartCheckoutTest - Test class untuk alur Add to Cart hingga Checkout.
 *
 * Test Cases:
 * ✅ TC-CART-01: Add satu produk ke cart
 * ✅ TC-CART-02: Add beberapa produk ke cart
 * ✅ TC-CART-03: Full checkout flow hingga order complete
 * ❌ TC-CART-04: Checkout tanpa info pengiriman (negative)
 *
 * Setiap test di-reset ke halaman Products via @BeforeMethod.
 */
public class CartCheckoutTest extends BaseTest {

    private LoginPage    loginPage;
    private ProductsPage productsPage;
    private CartPage     cartPage;
    private CheckoutPage checkoutPage;

    // Data Test
    private static final String FIRST_NAME = "Evan";
    private static final String LAST_NAME  = "Tester";
    private static final String ZIP_CODE   = "12345";

    // ============================================================
    // Reset & Login sebelum SETIAP test method
    // Cart akan selalu kosong di awal karena app di-restart
    // ============================================================
    @BeforeMethod(alwaysRun = true)
    public void resetAndLogin() {
        System.out.println("\n[CartCheckoutTest] Reset app dan login ulang...");

        // Step 1: Restart app — cart otomatis kosong setelah restart
        AppReset.restartApp();

        // Step 2: Inisialisasi semua page objects
        loginPage    = new LoginPage();
        productsPage = new ProductsPage();
        cartPage     = new CartPage();
        checkoutPage = new CheckoutPage();

        // Step 3: Login
        loginPage.login("standard_user", "secret_sauce");

        // Step 4: Verifikasi di halaman Products
        Assert.assertTrue(productsPage.isOnProductsPage(),
                "Gagal masuk ke halaman Products sebelum test cart.");

        System.out.println("[CartCheckoutTest] Login berhasil. Cart kosong. Siap test.");
    }

    // ============================================================
    // TC-CART-01: Add Satu Produk ke Cart
    // ============================================================

    /**
     * TC-CART-01: Verifikasi satu produk berhasil ditambahkan ke cart.
     *
     * Pre-condition : Login, di halaman Products, cart kosong
     * Steps         : 1. Klik ADD TO CART produk pertama
     *                 2. Navigasi ke Cart
     *                 3. Verifikasi ada 1 item
     * Expected      : Cart berisi tepat 1 item
     */
    @Test(priority = 1, description = "TC-CART-01: Add 1 produk ke cart")
    public void testAddSingleProductToCart() {
        System.out.println("\n--- TC-CART-01: Add satu produk ke cart ---");

        // Step 1: Tambah produk pertama
        productsPage.addFirstProductToCart();

        // Step 2: Buka cart
        productsPage.goToCart();

        // Step 3: Verifikasi
        Assert.assertTrue(cartPage.isOnCartPage(), "Harus berada di halaman Cart.");
        Assert.assertEquals(cartPage.getCartItemCount(), 1,
                "Cart harus berisi 1 item.");

        System.out.println("✅ TC-CART-01 PASSED: 1 produk berhasil ditambahkan ke cart.");
    }

    // ============================================================
    // TC-CART-02: Add Beberapa Produk ke Cart
    // ============================================================

    /**
     * TC-CART-02: Verifikasi beberapa produk dapat ditambahkan ke cart.
     *
     * Pre-condition : Login, di halaman Products, cart kosong
     * Steps         : 1. Tambah produk ke-1
     *                 2. Tambah produk ke-2
     *                 3. Buka cart, verifikasi 2 item
     * Expected      : Cart berisi 2 item
     */
    @Test(priority = 2, description = "TC-CART-02: Add beberapa produk ke cart")
    public void testAddMultipleProductsToCart() {
        System.out.println("\n--- TC-CART-02: Add beberapa produk ke cart ---");

        // Step 1: Tambah 2 produk
        productsPage.addProductToCartByIndex(1);
        productsPage.addProductToCartByIndex(2);

        // Step 2: Buka cart
        productsPage.goToCart();

        // Step 3: Verifikasi 2 item
        Assert.assertTrue(cartPage.isOnCartPage(), "Harus berada di halaman Cart.");
        Assert.assertEquals(cartPage.getCartItemCount(), 2,
                "Cart harus berisi 2 item.");

        System.out.println("✅ TC-CART-02 PASSED: 2 produk berhasil ditambahkan ke cart.");
    }

    // ============================================================
    // TC-CART-03: Full Checkout Flow
    // ============================================================

    /**
     * TC-CART-03: Verifikasi alur checkout lengkap sampai order complete.
     *
     * Pre-condition : Login, di halaman Products, cart kosong
     * Steps         : 1. Add produk ke cart
     *                 2. Buka cart → klik CHECKOUT
     *                 3. Isi info pengiriman → CONTINUE
     *                 4. Review → FINISH
     *                 5. Verifikasi order complete
     * Expected      : Halaman "CHECKOUT: COMPLETE!" + pesan THANK YOU tampil
     */
    @Test(priority = 3, description = "TC-CART-03: Full checkout flow hingga order complete")
    public void testFullCheckoutFlow() {
        System.out.println("\n--- TC-CART-03: Full checkout flow ---");

        // FASE 1: Add produk ke cart
        productsPage.addFirstProductToCart();

        // FASE 2: Buka cart & verifikasi
        productsPage.goToCart();
        Assert.assertTrue(cartPage.isOnCartPage(), "Harus di halaman Cart.");
        Assert.assertTrue(cartPage.getCartItemCount() > 0, "Cart harus ada item.");

        // FASE 3: Mulai checkout
        cartPage.clickCheckout();
        Assert.assertTrue(checkoutPage.isOnCheckoutInfoPage(),
                "Harus di halaman Checkout Information.");

        // FASE 4: Isi info pengiriman
        checkoutPage.fillShippingInfo(FIRST_NAME, LAST_NAME, ZIP_CODE);
        Assert.assertTrue(checkoutPage.isOnCheckoutOverviewPage(),
                "Harus di halaman Checkout Overview.");

        // FASE 5: Konfirmasi pesanan
        checkoutPage.clickFinish();

        // FASE 6: Verifikasi order berhasil
        Assert.assertTrue(checkoutPage.isOrderCompleted(),
                "Halaman konfirmasi order tidak muncul.");
        Assert.assertTrue(checkoutPage.isThankYouMessageDisplayed(),
                "Pesan THANK YOU tidak muncul.");

        System.out.println("✅ TC-CART-03 PASSED: Checkout berhasil!");
    }

    // ============================================================
    // TC-CART-04: Checkout Tanpa Info Pengiriman (Negative)
    // ============================================================

    /**
     * TC-CART-04: Verifikasi sistem menolak checkout tanpa info pengiriman.
     *
     * Pre-condition : Login, di halaman Products, cart kosong
     * Steps         : 1. Add produk ke cart
     *                 2. Buka cart → klik CHECKOUT
     *                 3. Klik CONTINUE tanpa isi form apapun
     * Expected      : Tetap di halaman info / muncul pesan error validasi
     */
    @Test(priority = 4, description = "TC-CART-04 [NEGATIVE]: Checkout gagal tanpa info pengiriman")
    public void testCheckoutWithoutShippingInfo() {
        System.out.println("\n--- TC-CART-04 [NEGATIVE]: Checkout tanpa info pengiriman ---");

        // Step 1: Add produk ke cart
        productsPage.addFirstProductToCart();

        // Step 2: Buka cart
        productsPage.goToCart();
        Assert.assertTrue(cartPage.isOnCartPage(), "Harus di halaman Cart.");

        // Step 3: Mulai checkout
        cartPage.clickCheckout();
        Assert.assertTrue(checkoutPage.isOnCheckoutInfoPage(),
                "Harus di halaman Checkout Information.");

        // Step 4: Klik CONTINUE tanpa isi form
        checkoutPage.clickContinue();

        // Step 5: Verifikasi TIDAK bisa lanjut ke overview
        boolean masihDiInfoPage   = checkoutPage.isOnCheckoutInfoPage();
        boolean tidakDiOverview   = !checkoutPage.isOnCheckoutOverviewPage();

        Assert.assertTrue(masihDiInfoPage || tidakDiOverview,
                "Sistem harus menolak checkout ketika form kosong.");

        System.out.println("✅ TC-CART-04 PASSED: Checkout ditolak tanpa info pengiriman.");
    }

    @Test(priority = 1)
public void SIT_Login() {
         AppReset.restartApp();
    loginPage.login("standard_user", "secret_sauce");
    Assert.assertTrue(productsPage.isOnProductsPage());
}

@Test(priority = 2, dependsOnMethods = "SIT_Login")
public void SIT_Sort() {
        
    productsPage.sortByPriceLowToHigh();
    Assert.assertTrue(productsPage.isPriceSortedLowToHigh());
}

@Test(priority = 3, dependsOnMethods = "SIT_Sort")
public void SIT_AddToCart() {
        
    productsPage.addProductToCartByIndex(1);
    productsPage.goToCart();
    Assert.assertTrue(cartPage.isOnCartPage());
}

@Test(priority = 4, dependsOnMethods = "SIT_AddToCart")
public void SIT_Checkout() {
    productsPage.goToCart();    
    cartPage.clickCheckout();

    checkoutPage.fillCheckoutInformation(
            "Evan",
            "QA",
            "12345"
    );

    checkoutPage.clickContinue();
}

@Test(priority = 5, dependsOnMethods = "SIT_Checkout")
public void SIT_Finish() {
         
    checkoutPage.clickFinish();
    Assert.assertTrue(checkoutPage.isCheckoutComplete());
}
}
