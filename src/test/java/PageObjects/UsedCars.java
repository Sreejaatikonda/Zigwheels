package PageObjects;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.ExcelWriter;
import java.util.List;
public class UsedCars extends BasePage {
    By selectchennai = By.xpath("//*[@data-value='Chennai']");
    By Models=By.xpath("//ul[@class='zw-sr-secLev usedCarMakeModelList popularModels ml-20 mt-10']/descendant::label");
    // By Models = By.xpath("//div[@class='pl-30 zw-sr-paddingLeft']/child::a");
    ExcelWriter excelwriter;
    public UsedCars(WebDriver driver) {
        super(driver);
    }
    public void chennai() {
        wait.until(ExpectedConditions.elementToBeClickable(selectchennai)).click();
        try {
            wait.until(ExpectedConditions.stalenessOf(
                    driver.findElement(By.xpath("//div[@class='pl-30 zw-sr-paddingLeft']/child::a"))
            ));
        } catch (Exception e) {
        }
        System.out.println("Selected Chennai ");
    }
    public void models() {
        //wait.until(ExpectedConditions.visibilityOfAllElements(Models));
        List<WebElement> models = driver.findElements(Models);
        System.out.println("Popular Models ");
        for (WebElement model: models){
            System.out.println(model.getText());
        }
        excelwriter = new ExcelWriter("Popular cars in chennai");
        excelwriter.writeUsedCars(models);
        excelwriter.saveToFile("test-output/Excel/usedCars.xlsx");
    }
}