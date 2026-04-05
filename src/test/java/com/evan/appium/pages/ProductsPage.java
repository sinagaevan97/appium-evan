package com.evan.appium.pages;

import com.evan.appium.utils.DriverManager;
import com.evan.appium.utils.WaitUtils;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * ProductsPage - Page Object Model untuk halaman Daftar Produk.
 *
 * Berisi semua locator dan aksi pada halaman Products, termasuk:
 * - Fungsi sorting produk (termurah/termahal)
 * - Navigasi ke detail produk
 * - Penambahan produk ke cart
 */
public class ProductsPage {

    // ============================================================
    // Locator Element - Halaman Products
    // ============================================================

    /** Judul halaman "PRODUCTS" */
    private final By productsTitle = By.xpath("//android.widget.TextView[@text='PRODUCTS']");

    /** Tombol filter/sort (ikon di pojok kanan atas) */
    private final By sortButton = By.xpath("//*[@content-desc='test-Modal Selector Button']");

    /** Opsi sort "Price (low to high)" - termurah dulu */
    private final By sortLowToHigh = By.xpath("//*[@text='Price (low to high)']");

    /** Opsi sort "Price (high to low)" - termahal dulu */
    private final By sortHighToLow = By.xpath("//*[@text='Price (high to low)']");

    /** Semua label harga produk yang tampil di daftar */
    private final By productPrices = By.xpath("//*[@content-desc='test-Price']");

    /** Semua nama produk yang tampil di daftar */
    private final By productNames = By.xpath("//*[@content-desc='test-Item title']");

    /** Tombol "ADD TO CART" pada produk pertama */
    private final By firstAddToCartButton = By.xpath("(//*[@content-desc='test-ADD TO CART'])[1]");

    /** Semua item produk dalam daftar */
    private final By productItems = By.xpath("//*[@content-desc='test-Item']");

    // ============================================================
    // Actions - Sort Produk
    // ============================================================

    /**
     * Membuka modal filter/sort produk.
     */
    public void openSortModal() {
        // Tunggu dan klik tombol sort
        WaitUtils.waitForClickability(sortButton).click();
        System.out.println("[ProductsPage] Modal sort dibuka.");
    }

    /**
     * Mengurutkan produk dari harga TERMURAH ke termahal (Low to High).
     * Skenario: User ingin melihat produk paling murah terlebih dahulu.
     */
    public void sortByPriceLowToHigh() {
        // Step 1: Buka modal pilihan sort
        openSortModal();

        // Step 2: Pilih opsi "Price (low to high)"
        WaitUtils.waitForClickability(sortLowToHigh).click();
        System.out.println("[ProductsPage] Produk diurutkan: Termurah → Termahal.");
    }

    /**
     * Mengurutkan produk dari harga TERMAHAL ke termurah (High to Low).
     * Skenario: User ingin melihat produk paling mahal terlebih dahulu.
     */
    public void sortByPriceHighToLow() {
        // Step 1: Buka modal pilihan sort
        openSortModal();

        // Step 2: Pilih opsi "Price (high to low)"
        WaitUtils.waitForClickability(sortHighToLow).click();
        System.out.println("[ProductsPage] Produk diurutkan: Termahal → Termurah.");
    }

    // ============================================================
    // Actions - Verifikasi Sort
    // ============================================================

    /**
     * Mengambil semua harga produk yang saat ini tampil di halaman.
     * Harga dikembalikan sebagai List<Double> untuk perbandingan numerik.
     *
     * @return List harga produk dalam urutan tampil
     */
    public List<Double> getAllProductPrices() {
        // Ambil semua element harga produk
        List<WebElement> priceElements = DriverManager.getDriver().findElements(productPrices);

        // Konversi teks harga (misal "$9.99") menjadi angka (9.99)
        List<Double> prices = priceElements.stream()
                .map(el -> {
                    String priceText = el.getText();
                    // Hapus simbol "$" dan parse menjadi double
                    return Double.parseDouble(priceText.replace("$", "").trim());
                })
                .collect(java.util.stream.Collectors.toList());

        System.out.println("[ProductsPage] Harga produk saat ini: " + prices);
        return prices;
    }

    /**
     * Memverifikasi bahwa produk sudah terurut dari termurah ke termahal.
     *
     * @return true jika urutan ascending (naik)
     */
    public boolean isPriceSortedLowToHigh() {
        List<Double> prices = getAllProductPrices();

        // Periksa setiap pasangan harga berurutan
        for (int i = 0; i < prices.size() - 1; i++) {
            if (prices.get(i) > prices.get(i + 1)) {
                System.out.println("[ProductsPage] Sort Low-to-High GAGAL: " +
                        prices.get(i) + " > " + prices.get(i + 1));
                return false;
            }
        }
        System.out.println("[ProductsPage] Verifikasi Sort Low-to-High: BERHASIL");
        return true;
    }

    /**
     * Memverifikasi bahwa produk sudah terurut dari termahal ke termurah.
     *
     * @return true jika urutan descending (turun)
     */
    public boolean isPriceSortedHighToLow() {
        List<Double> prices = getAllProductPrices();

        // Periksa setiap pasangan harga berurutan
        for (int i = 0; i < prices.size() - 1; i++) {
            if (prices.get(i) < prices.get(i + 1)) {
                System.out.println("[ProductsPage] Sort High-to-Low GAGAL: " +
                        prices.get(i) + " < " + prices.get(i + 1));
                return false;
            }
        }
        System.out.println("[ProductsPage] Verifikasi Sort High-to-Low: BERHASIL");
        return true;
    }

    // ============================================================
    // Actions - Cart
    // ============================================================

    /**
     * Menambahkan produk pertama dalam daftar ke cart.
     * Klik tombol "ADD TO CART" pada produk pertama.
     */
    public void addFirstProductToCart() {
        // Tunggu tombol "ADD TO CART" pertama bisa diklik
        WaitUtils.waitForClickability(firstAddToCartButton).click();
        System.out.println("[ProductsPage] Produk pertama ditambahkan ke cart.");
    }

    /**
     * Menambahkan produk berdasarkan indeks ke cart (dimulai dari 1).
     *
     * @param index Urutan produk (1 = produk pertama)
     */
    public void addProductToCartByIndex(int index) {
        By addToCartByIndex = By.xpath(
                "(//*[@content-desc='test-ADD TO CART'])[" + index + "]"
        );
        WaitUtils.scrollToElement(addToCartByIndex);
        WaitUtils.waitForClickability(addToCartByIndex).click();
        System.out.println("[ProductsPage] Produk ke-" + index + " ditambahkan ke cart.");
    }

    /**
     * Mengklik ikon cart di navigation bar untuk menuju halaman cart.
     */
    public void goToCart() {
        By cartIcon = By.xpath("//*[@content-desc='test-Cart']");
        WaitUtils.waitForClickability(cartIcon).click();
        System.out.println("[ProductsPage] Navigasi ke halaman Cart.");
    }

    /**
     * Memeriksa apakah halaman produk sudah tampil.
     *
     * @return true jika judul "PRODUCTS" terlihat
     */
    public boolean isOnProductsPage() {
        try {
            return WaitUtils.waitForVisibility(productsTitle).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
