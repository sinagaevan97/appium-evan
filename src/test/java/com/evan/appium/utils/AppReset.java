package com.evan.appium.utils;

/**
 * AppReset - Utility untuk reset aplikasi ke state awal (halaman Login).
 *
 * Digunakan di @BeforeMethod setiap test class agar setiap test
 * selalu dimulai dari kondisi bersih (app restart dari awal).
 */
public class AppReset {

    private static final String APP_PACKAGE = "com.swaglabsmobileapp";

    /**
     * Restart aplikasi sepenuhnya ke halaman Login.
     * Terminate app dulu, tunggu sebentar, lalu activate lagi.
     */
    public static void restartApp() {
        try {
            // Step 1: Tutup aplikasi
            DriverManager.getDriver().terminateApp(APP_PACKAGE);

            // Step 2: Tunggu app benar-benar tertutup
            Thread.sleep(1500);

            // Step 3: Buka aplikasi kembali dari awal
            DriverManager.getDriver().activateApp(APP_PACKAGE);

            // Step 4: Tunggu hingga halaman login fully loaded
            Thread.sleep(2500);

            System.out.println("[AppReset] App berhasil di-restart ke halaman Login.");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            System.out.println("[AppReset] Gagal restart app: " + e.getMessage());
            // Coba activate saja kalau terminate gagal
            DriverManager.getDriver().activateApp(APP_PACKAGE);
            try { Thread.sleep(2500); } catch (InterruptedException ignored) {}
        }
    }

    /**
     * Logout dari aplikasi jika sedang login,
     * lalu kembali ke halaman Login.
     */
    public static void logoutIfLoggedIn() {
        try {
            // Coba klik menu burger (hamburger menu) untuk logout
            org.openqa.selenium.WebElement menuButton = DriverManager.getDriver()
                .findElement(org.openqa.selenium.By.xpath(
                    "//*[@content-desc='test-Menu'] | //*[@content-desc='open menu']"
                ));
            menuButton.click();
            Thread.sleep(500);

            // Klik tombol LOGOUT
            org.openqa.selenium.WebElement logoutButton = DriverManager.getDriver()
                .findElement(org.openqa.selenium.By.xpath(
                    "//*[@content-desc='test-LOGOUT'] | //*[@text='LOGOUT']"
                ));
            logoutButton.click();
            Thread.sleep(1000);

            System.out.println("[AppReset] Logout berhasil.");

        } catch (Exception e) {
            // Kalau tidak bisa logout (mungkin sudah di halaman login), restart saja
            System.out.println("[AppReset] Tidak bisa logout, restart app...");
            restartApp();
        }
    }
}
