package comparePricesAutomation.TravellingApp;

import org.testng.annotations.Test;

public class CompareJourneyPrices {

    @Test
    public void comparePrices() {

        int dep = PriceStore.departurePrice;
        int ret = PriceStore.returnPrice;

        System.out.println("🔵 Departure = ₹" + dep);
        System.out.println("🟢 Return = ₹" + ret);

        if (dep < ret) {
            System.out.println("✨ CHEAPER JOURNEY: DEPARTURE → ₹" + dep);
        } 
        else if (ret < dep) {
            System.out.println("✨ CHEAPER JOURNEY: RETURN → ₹" + ret);
        } 
        else {
            System.out.println("✨ BOTH JOURNEYS COST THE SAME!");
        }
    }
}
