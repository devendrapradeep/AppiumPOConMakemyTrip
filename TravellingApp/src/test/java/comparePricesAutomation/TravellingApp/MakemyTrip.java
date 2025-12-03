package comparePricesAutomation.TravellingApp;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import io.appium.java_client.AppiumBy;

public class MakemyTrip extends BaseTest {

    @Test
    public void getUpTripPrice() throws InterruptedException {

        System.out.println("✅ App launched successfully!");

        /* ------------------------
           SELECT ROUND TRIP
        ------------------------- */
        driver.findElement(AppiumBy.accessibilityId("primary_lob_FLT_title")).click();
        driver.findElement(By.xpath("//android.widget.TextView[@text='ROUNDTRIP']")).click();


        /* ------------------------
           SELECT FROM CITY - HYD
        ------------------------- */
        driver.findElement(By.id("com.makemytrip:id/from_to_et")).click();
        driver.findElement(By.id("com.makemytrip:id/departure_city_input")).sendKeys("Hyd");
        driver.findElement(By.xpath("//android.widget.TextView[@text='HYD']")).click();


        /* ------------------------
           SELECT TO CITY - GOA
        ------------------------- */
        Thread.sleep(2000);
        driver.findElement(By.id("com.makemytrip:id/tv_to_et")).click();
        driver.findElement(By.id("com.makemytrip:id/arrival_city_input")).sendKeys("goa");
        driver.findElement(By.xpath("//android.widget.TextView[@text='GOI']")).click();


        /* ------------------------
           SELECT RETURN DATE
        ------------------------- */
        driver.findElement(By.id("com.makemytrip:id/tv_arrival")).click();
        Thread.sleep(2000);
        driver.findElement(AppiumBy.accessibilityId("11 DEC 2025 Tap to select")).click();
        driver.findElement(By.id("com.makemytrip:id/btnDone")).click();


        /* ------------------------
           SEARCH FLIGHTS
        ------------------------- */
        driver.findElement(By.id("com.makemytrip:id/search_button_flat")).click();


        /* ------------------------
           APPLY FILTERS (Non-stop + 6AM–12PM)
        ------------------------- */
        driver.findElement(By.id("com.makemytrip:id/filter_sort_icon")).click();
        driver.findElement(By.xpath("(//android.widget.TextView[@text='Non Stop'])[1]")).click();
        driver.findElement(By.xpath("(//android.widget.TextView[@text='6AM-12 Noon'])[1]")).click();
        driver.findElement(By.xpath("//android.widget.TextView[@resource-id='com.makemytrip:id/apply_button']")).click();


        /* ------------------------
           SELECT AIR INDIA EXPRESS (DEPARTURE)
        ------------------------- */
        driver.findElement(By.xpath("//android.widget.TextView[@text='Air India Express']")).click();


        /* ------------------------
           REOPEN FILTERS ICON (Ensure Proper UI State)
        ------------------------- */
        driver.findElement(By.xpath("//android.widget.ImageView[@resource-id='com.makemytrip:id/filter_sort_icon']")).click();



        /* ===================================================
                       EXTRACT DEPARTURE PRICE
        ==================================================== */
        String priceText = driver.findElement(
                By.xpath("//android.view.ViewGroup[@resource-id='com.makemytrip:id/departure_layout']" +
                        "//android.widget.TextView[contains(@text,'₹')]")
        ).getText();

        int departurePrice = Integer.parseInt(priceText.replace("₹", "").replace(",", "").trim());

        System.out.println("🟦 Departure Price = ₹" + departurePrice);

        // Store in PriceStore
        PriceStore.departurePrice = departurePrice;



        /* ===================================================
                       EXTRACT RETURN PRICE
        ==================================================== */
        Thread.sleep(3000);

        // Apply filters again for return card
        driver.findElement(By.xpath("(//android.widget.TextView[@text='Non Stop'])[1]")).click();
        driver.findElement(By.xpath("(//android.widget.TextView[@text='6AM-12 Noon'])[1]")).click();
        driver.findElement(By.xpath("//android.widget.TextView[@resource-id='com.makemytrip:id/apply_button']")).click();

        // Open return flight section
        driver.findElement(By.xpath("(//android.widget.TextView[@resource-id='com.makemytrip:id/card_heading'])[1]")).click();

        // Extract price
        String returnPriceText = driver.findElement(
                By.xpath("//android.view.ViewGroup[@resource-id='com.makemytrip:id/return_layout']" +
                        "//android.widget.TextView[contains(@text,'₹')]")
        ).getText();

        int returnPrice = Integer.parseInt(returnPriceText.replace("₹", "").replace(",", "").trim());

        System.out.println("🟩 Return Price = ₹" + returnPrice);

        // Store in PriceStore
        PriceStore.returnPrice = returnPrice;
    }
}
