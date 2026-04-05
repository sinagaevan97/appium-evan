package com.evan.appium.utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.Map;
import java.time.Duration;

/**
 * WaitUtils - Utility class untuk explicit wait pada Appium.
 *
 * Menyediakan method-method menunggu kondisi tertentu
 * sebelum berinteraksi dengan element UI.
 */
public class WaitUtils {

    // ============================================================
    // Timeout default untuk explicit wait (dalam detik)
    // ============================================================
    private static final int DEFAULT_TIMEOUT = 15;

    /**
     * Menunggu hingga element dapat ditemukan dan terlihat di layar.
     *
     * @param locator By locator dari element yang ditunggu
     * @return WebElement yang sudah visible
     */
    public static WebElement waitForVisibility(By locator) {
        AndroidDriver driver = DriverManager.getDriver();

        // Membuat WebDriverWait dengan timeout default
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));

        // Menunggu hingga element visible
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Menunggu hingga element dapat diklik (visible + enabled).
     *
     * @param locator By locator dari element yang ditunggu
     * @return WebElement yang siap diklik
     */
    public static WebElement waitForClickability(By locator) {
        AndroidDriver driver = DriverManager.getDriver();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));

        // Menunggu hingga element bisa diklik
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Menunggu hingga element dengan teks tertentu muncul di layar.
     *
     * @param locator By locator dari element
     * @param text    Teks yang diharapkan ada pada element
     * @return true jika teks muncul sebelum timeout
     */
    public static boolean waitForTextPresent(By locator, String text) {
        AndroidDriver driver = DriverManager.getDriver();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));

        // Menunggu hingga teks muncul pada element
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    /**
     * Memberikan jeda waktu tetap (hard wait).
     * Gunakan hanya jika explicit wait tidak memungkinkan.
     *
     * @param milliseconds Waktu tunggu dalam milidetik
     */
    public static void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    public static void scrollToElement(By locator) {
    AndroidDriver driver = DriverManager.getDriver();

    int maxScroll = 5;

    for (int i = 0; i < maxScroll; i++) {
        try {
            driver.findElement(locator);
            return;
        } catch (Exception e) {
            driver.executeScript("mobile: scrollGesture", Map.of(
                    "left", 100,
                    "top", 100,
                    "width", 800,
                    "height", 1600,
                    "direction", "down",
                    "percent", 0.8
            ));
        }
    }
}
}
