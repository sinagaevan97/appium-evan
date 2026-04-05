package com.evan.appium.pages;

import com.evan.appium.utils.WaitUtils;

import io.appium.java_client.AppiumBy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/**
 * CheckoutPage - Page Object Model untuk alur Checkout Swag Labs.
 *
 * Mencakup dua langkah utama dalam proses checkout:
 * - Step 1: Isi informasi pengiriman (nama & zip code)
 * - Step 2: Review pesanan sebelum konfirmasi
 * - Halaman konfirmasi order berhasil
 */
public class CheckoutPage {

    // ============================================================
    // Locator - Checkout Step 1: Informasi Pengiriman
    // ============================================================

    /** Judul "CHECKOUT: INFORMATION" */
    private final By checkoutInfoTitle = By.xpath("//android.widget.TextView[@text='CHECKOUT: INFORMATION']");

    /** Field input First Name */
    private final By firstNameField = By.xpath("//*[@content-desc='test-First Name']");

    /** Field input Last Name */
    private final By lastNameField = By.xpath("//*[@content-desc='test-Last Name']");

    /** Field input Zip/Postal Code */
    private final By zipCodeField = By.xpath("//*[@content-desc='test-Zip/Postal Code']");

    /** Tombol CONTINUE setelah mengisi informasi */
    private final By continueButton = By.xpath("//*[@content-desc='test-CONTINUE']");

    // ============================================================
    // Locator - Checkout Step 2: Review Pesanan
    // ============================================================

    /** Judul "CHECKOUT: OVERVIEW" */
    private final By checkoutOverviewTitle = By.xpath("//android.widget.TextView[@text='CHECKOUT: OVERVIEW']");

    /** Harga total yang ditampilkan */
    private final By totalPrice = By.xpath("//*[@content-desc='test-Price Total']//android.widget.TextView[2]");

    /** Tombol FINISH untuk konfirmasi pesanan */
    private final By finishButton = By.xpath("//*[@content-desc='test-FINISH']");

    // ============================================================
    // Locator - Halaman Konfirmasi Order
    // ============================================================

    /** Judul "CHECKOUT: COMPLETE!" */
    private final By orderCompleteTitle = By.xpath("//android.widget.TextView[@text='CHECKOUT: COMPLETE!']");

    /** Pesan sukses "THANK YOU FOR YOU ORDER" */
    private final By thankYouMessage = By.xpath("//android.widget.TextView[@text='THANK YOU FOR YOU ORDER']");

    /** Tombol kembali ke halaman utama */
    private final By backHomeButton = By.xpath("//*[@content-desc='test-BACK HOME']");

    // ============================================================
    // Actions - Step 1: Isi Informasi Pengiriman
    // ============================================================

    /**
     * Memeriksa apakah halaman informasi checkout sudah tampil.
     *
     * @return true jika judul "CHECKOUT: INFORMATION" terlihat
     */
    public boolean isOnCheckoutInfoPage() {
        try {
            return WaitUtils.waitForVisibility(checkoutInfoTitle).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Mengisi field First Name pada form checkout.
     *
     * @param firstName Nama depan pembeli
     */
    public void enterFirstName(String firstName) {
        WebElement field = WaitUtils.waitForClickability(firstNameField);
        field.clear();
        field.sendKeys(firstName);
        System.out.println("[CheckoutPage] First Name diisi: " + firstName);
    }

    /**
     * Mengisi field Last Name pada form checkout.
     *
     * @param lastName Nama belakang pembeli
     */
    public void enterLastName(String lastName) {
        WebElement field = WaitUtils.waitForClickability(lastNameField);
        field.clear();
        field.sendKeys(lastName);
        System.out.println("[CheckoutPage] Last Name diisi: " + lastName);
    }

    /**
     * Mengisi field Zip/Postal Code pada form checkout.
     *
     * @param zipCode Kode pos
     */
    public void enterZipCode(String zipCode) {
        WebElement field = WaitUtils.waitForClickability(zipCodeField);
        field.clear();
        field.sendKeys(zipCode);
        System.out.println("[CheckoutPage] Zip Code diisi: " + zipCode);
    }

    /**
     * Mengisi semua informasi pengiriman sekaligus.
     *
     * @param firstName Nama depan
     * @param lastName  Nama belakang
     * @param zipCode   Kode pos
     */
    public void fillShippingInfo(String firstName, String lastName, String zipCode) {
        // Step 1: Isi nama depan
        enterFirstName(firstName);

        // Step 2: Isi nama belakang
        enterLastName(lastName);

        // Step 3: Isi kode pos
        enterZipCode(zipCode);

        // Step 4: Tekan tombol CONTINUE
        clickContinue();
    }

    /**
     * Menekan tombol CONTINUE untuk melanjutkan ke step berikutnya.
     */
    public void clickContinue() {
        WaitUtils.waitForClickability(continueButton).click();
        System.out.println("[CheckoutPage] Tombol CONTINUE ditekan.");
    }

    // ============================================================
    // Actions - Step 2: Review & Konfirmasi Pesanan
    // ============================================================

    /**
     * Memeriksa apakah halaman review/overview sudah tampil.
     *
     * @return true jika judul "CHECKOUT: OVERVIEW" terlihat
     */
    public boolean isOnCheckoutOverviewPage() {
        try {
            return WaitUtils.waitForVisibility(checkoutOverviewTitle).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Menekan tombol FINISH untuk menyelesaikan pembelian.
     */
    public void clickFinish() {
         scrollToFinish();
        WaitUtils.waitForClickability(finishButton).click();
        System.out.println("[CheckoutPage] Tombol FINISH ditekan - Pesanan dikonfirmasi.");
    }

    // ============================================================
    // Actions - Halaman Konfirmasi
    // ============================================================

    /**
     * Memeriksa apakah order berhasil dikonfirmasi.
     *
     * @return true jika halaman "CHECKOUT: COMPLETE!" tampil
     */
    public boolean isOrderCompleted() {
        try {
            return WaitUtils.waitForVisibility(orderCompleteTitle).isDisplayed();
        } catch (Exception e) {
            System.out.println("[CheckoutPage] Halaman konfirmasi order tidak muncul.");
            return false;
        }
    }

    /**
     * Memeriksa apakah pesan "THANK YOU" tampil setelah order selesai.
     *
     * @return true jika pesan terima kasih terlihat
     */
    public boolean isThankYouMessageDisplayed() {
        try {
            return WaitUtils.waitForVisibility(thankYouMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Kembali ke halaman utama (Products) setelah order selesai.
     */
    public void clickBackHome() {
        WaitUtils.waitForClickability(backHomeButton).click();
        System.out.println("[CheckoutPage] Kembali ke halaman utama.");
    }

    private void scrollToFinish() {
    WaitUtils.scrollToElement(finishButton);
}

public void fillCheckoutInformation(String firstName, String lastName, String postalCode) {

    WaitUtils.waitForVisibility(firstNameField).sendKeys(firstName);
    WaitUtils.waitForVisibility(lastNameField).sendKeys(lastName);
    WaitUtils.waitForVisibility(postalCodeField).sendKeys(postalCode);

    WaitUtils.waitForClickability(continueButton).click();

    System.out.println("[CheckoutPage] Checkout information diisi.");
}
}
