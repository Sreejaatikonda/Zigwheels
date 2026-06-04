package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Set;

public class LoginPage extends BasePage{

    JavascriptExecutor js = (JavascriptExecutor) driver;
    By googleIcon = By.xpath("//*[@id=\"myModal3-modal-content\"]/div[1]/div/div[3]/div[6]/div/span[2]");
    By emailBox = By.xpath("//input[@class='whsOnd zHQkBf']");
    By nextBtn = By.xpath("//*[text()='Next']");
    By errorMsg = By.xpath("//div[@class='Ekjuhf Jj6Lae']");


    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void selectGoogle(){

        wait.until(ExpectedConditions.presenceOfElementLocated(googleIcon)).click();

    }
    public void sendInvalidMail(){

        String parent= driver.getWindowHandle();
        Set<String> handle= driver.getWindowHandles();
        for(String k:handle)
        {
//
            if(!k.equals(parent))
            {
                driver.switchTo().window(k);
            }
        }

        wait.until(ExpectedConditions.elementToBeClickable(emailBox)).sendKeys("error@.com");
        wait.until(ExpectedConditions.elementToBeClickable(nextBtn)).click();
    }
    public void getErrorMsg(){
        WebElement error = driver.findElement(errorMsg);
        System.out.println(error.getText());
    }

    public void takeScreenshot(){
        captureScreenshot(driver);
    }
}
