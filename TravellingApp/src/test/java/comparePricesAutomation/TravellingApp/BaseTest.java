package comparePricesAutomation.TravellingApp;

import java.net.URI;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class BaseTest {
    public AndroidDriver driver;

    @BeforeClass
    public void configureAppium() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("OnePlus Nord");
        options.setUdid("884f487b");
        options.setPlatformName("Android");
        options.setPlatformVersion("14");
        options.setAutomationName("UiAutomator2");
        options.setNoReset(true);

        options.setCapability("appium:autoGrantPermissions", true);
        options.setCapability("appium:ignoreHiddenApiPolicyError", true);

        options.setAppPackage("com.makemytrip");
        options.setAppActivity("com.mmt.travel.app.home.ui.SplashActivity");

        driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    // ---------- POPUP HANDLING ----------
    public void handlePopupsWithRetry() throws InterruptedException {
        for (int i = 0; i < 5; i++) {
            handleAllPopups();
            Thread.sleep(800);
        }
    }

    public void closePopup(By locator) {
        try {
            if (driver.findElements(locator).size() > 0) {
                driver.findElement(locator).click();
                Thread.sleep(500);
                System.out.println("Closed popup: " + locator);
            }
        } catch (Exception ignore) {}
    }

    public void handleAllPopups() {
        closePopup(By.xpath("//android.widget.ImageView[@content-desc='close']"));
        closePopup(By.xpath("//android.widget.TextView[@text='Skip for now']"));
        closePopup(By.xpath("//android.widget.Button[@text='Allow']"));
        closePopup(By.id("com.makemytrip:id/btn_skip"));
        closePopup(By.id("com.android.permissioncontroller:id/permission_allow_button"));
    }

    public void scrollInsideFilterList() {
        WebElement scrollArea = driver.findElement(By.xpath("//androidx.recyclerview.widget.RecyclerView"));

        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) scrollArea).getId(),
                "direction", "down",
                "percent", 0.85
        ));
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
