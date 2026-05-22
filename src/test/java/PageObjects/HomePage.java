package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePage {
    JavascriptExecutor js=(JavascriptExecutor) driver;
    By moreicon=By.xpath("//span[text()='MORE']");
    By selectused=By.xpath("//a[text()='Used Cars']");
    By newbike=By.xpath("//*[text()='NEW BIKES']");
    By upcoming=By.xpath("//*[text()='Upcoming Bikes']");
    By profileIcon = By.cssSelector("div#des_lIcon");




    public HomePage(WebDriver driver) {
        super(driver);
    }
    public void clickmore(){
        WebElement more = driver.findElement(moreicon);
        js.executeScript("arguments[0].click()", more);

        System.out.println("Clicked MORE ");

    }
    public void usedcars(){
        WebElement usedCars = driver.findElement(selectused);
        js.executeScript("arguments[0].click()", usedCars);

        System.out.println("Clicked Used Cars ");
    }
    public void clicknewbikes(){
        WebElement newbikes=driver.findElement(newbike);
        js.executeScript("arguments[0].click()", newbikes);

    }
    public void upcoming(){
        WebElement upcomings =
                driver.findElement(upcoming);

        js.executeScript("arguments[0].click()", upcomings);

    }
    public void clickProfile(){
        WebElement profile = driver.findElement(profileIcon);
        js.executeScript("arguments[0].click()", profile);
    }

}
