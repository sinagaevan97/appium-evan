package com.evan.appium.pages;

import com.evan.appium.utils.DriverManager;
import com.evan.appium.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * CartPage - Page Object Model untuk halaman Cart (Keranjang Belanja).
 *
 * Berisi semua locator dan aksi pada halaman Cart, termasuk:
 * - Verifikasi item di cart
 * - Navigasi ke halaman checkout
 */
public class CartPage {

    // ============================================================
    // Locator Element - Halaman Cart
    // ============================================================

    /** Judul halaman "YOUR CART" */
    private final By cartTitle = By.xpath("//android.widget.TextView[@text='YOUR CART']");

    /** Semua item yang ada di dalam cart */
    private final By cartItems = By.xpath("//*[@content-desc='test-Item']");

    /** Nama/judul tiap item dalam cart */
    private final By cartItemNames = By.xpath("//*[@content-desc='test-Item title']");

    /** Tombol "CHECKOUT" untuk lanjut ke proses checkout */
    private final By checkoutButton = By.xpath("//*[@content-desc='test-CHECKOUT']");

    /** Tombol "CONTINUE SHOPPING" untuk kembali ke daftar produk */
    private final By continueShoppingButton = By.xpath("//*[@content-desc='test-CONTINUE SHOPPING']");

    /** Tombol "REMOVE" untuk menghapus item dari cart */
    private final By removeItemButton = By.xpath("(//*[@content-desc='test-REMOVE'])[1]");

    // ============================================================
    // Actions - Halaman Cart
    // ============================================================

    /**
     * Memeriksa apakah halaman cart sudah tampil.
     *
     * @return true jika judul "YOUR CART" terlihat
     */
    public boolean isOnCartPage() {
        try {
            return WaitUtils.waitForVisibility(cartTitle).isDisplayed();
        } catch (Exception e) {
            System.out.println("[CartPage] Halaman cart tidak ditemukan.");
            return false;
        }
    }

    /**
     * Menghitung jumlah item yang ada di dalam cart.
     *
     * @return Jumlah item di cart
     */
    public int getCartItemCount() {
        List<WebElement> items = DriverManager.getDriver().findElements(cartItems);
        System.out.println("[CartPage] Jumlah item di cart: " + items.size());
        return items.size();
    }

    /**
     * Mengambil nama semua item yang ada di cart.
     *
     * @return List nama item di cart
     */
    public List<String> getCartItemNames() {
        List<WebElement> nameElements = DriverManager.getDriver().findElements(cartItemNames);
        List<String> names = nameElements.stream()
                .map(WebElement::getText)
                .collect(java.util.stream.Collectors.toList());
        System.out.println("[CartPage] Item di cart: " + names);
        return names;
    }

    /**
     * Menekan tombol CHECKOUT untuk melanjutkan ke proses pembayaran.
     */
    public void clickCheckout() {
        // Tunggu hingga tombol CHECKOUT bisa diklik
        WaitUtils.waitForClickability(checkoutButton).click();
        System.out.println("[CartPage] Tombol CHECKOUT ditekan.");
    }

    /**
     * Kembali ke halaman produk dengan menekan CONTINUE SHOPPING.
     */
    public void clickContinueShopping() {
        WaitUtils.waitForClickability(continueShoppingButton).click();
        System.out.println("[CartPage] Tombol CONTINUE SHOPPING ditekan.");
    }
}
