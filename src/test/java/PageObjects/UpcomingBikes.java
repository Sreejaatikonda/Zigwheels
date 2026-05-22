package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ExcelWriter;
import java.util.List;

public class UpcomingBikes extends BasePage{
    JavascriptExecutor js=(JavascriptExecutor) driver;
    By hondabikes=By.xpath("//*[text()='Honda']");
    By fourlakh=By.className("p-15");
    ExcelWriter excelWriter = new ExcelWriter("Upcoming bikes under 4 lakhs");

    public UpcomingBikes(WebDriver driver) {
        super(driver);
    }
    public void Honda(){
        WebElement brand =
                driver.findElement(hondabikes);

        js.executeScript("arguments[0].click()", brand);

    }
    public void printbiksunder4lakh(){
        List<WebElement> list = driver.findElements(fourlakh);
        excelWriter.headerForBikes();
        int i = 0;
        for (WebElement d : list) {

            String total = d.getText();
            String[] lines = total.split("\n");

            if (lines.length < 3) continue;

            String name = lines[0];
            String price = lines[1];
            String launch = lines[2];

            if (price.contains("Rs")) {

                if (price.contains("Lakh")) {

                    String val = price.split(" ")[1];   // e.g. 3.50
                    val = val.replace("Lakh", "").trim();

                    try {
                        double bikePrice = Double.parseDouble(val);

                        //  double maxPrice;
                        double maxPrice = 4;
                        if (bikePrice < maxPrice) {

                            System.out.println(name + " || " + price + " || " + launch);
                            excelWriter.writeBikes(name,price,launch,i);
                            i++;
                        }

                    } catch (Exception e) {
                        // ignore malformed values
                    }

                } else {
                    // price in thousands (always less than 1 lakh)
                    System.out.println(name + " || " + price + " || " + launch);
                    excelWriter.writeBikes(name,price,launch,i);
                    i++;
                }

            }
        }
        excelWriter.saveToFile("test-output/Excel/newBikes.xlsx");
    }
}
