package factory;

import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class baseclass {


    static WebDriver driver;
    static Properties p;
    static Logger logger;
    //private static ThreadLocal<WebDriver> tLDriver;//browser instant conflict(each thread will get seperate driver without overriding and conflicts)

    /*static {
        tLDriver = new ThreadLocal<>();
    }*/

    public static WebDriver initializeBrowser() throws IOException
    {
        p = getProperties();
        String executionEnv = p.getProperty("execution_env");
        String browser = p.getProperty("browser").toLowerCase();
        String os = p.getProperty("os").toLowerCase();

        if(executionEnv.equalsIgnoreCase("remote"))
        {
            DesiredCapabilities capabilities = new DesiredCapabilities();

            //os
            switch (os) {
                case "windows":
                    capabilities.setPlatform(Platform.WINDOWS);
                    break;
                case "mac":
                    capabilities.setPlatform(Platform.MAC);
                    break;
                case "linux":
                    capabilities.setPlatform(Platform.LINUX);
                    break;
                default:
                    System.out.println("No matching OS");
                    return null;
            }

            //browser
            switch (browser) {
                case "chrome":
                    capabilities.setBrowserName("chrome");
                    break;
                case "edge":
                    capabilities.setBrowserName("MicrosoftEdge");
                    break;
                case "firefox":
                    capabilities.setBrowserName("firefox");
                    break;
                default:
                    System.out.println("No matching browser");
                    return null;
            }

            driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),capabilities);

        }
        else if(executionEnv.equalsIgnoreCase("local"))
        {
            switch(browser.toLowerCase())
            {
                case "chrome":
                    ChromeOptions chromeOptions = new ChromeOptions();
                    // chromeOptions.setPageLoadStrategy(PageLoadStrategy.EAGER);
                    chromeOptions.addArguments("--disable-notifications");
                    driver=new ChromeDriver(chromeOptions);
                    break;
                case "edge":
                    EdgeOptions edgeOptions = new EdgeOptions();
                    //edgeOptions.setPageLoadStrategy(PageLoadStrategy.EAGER);
                    edgeOptions.addArguments("--disable-notifications");
                    driver=new EdgeDriver(edgeOptions);
                    break;
                case "firefox":
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    //firefoxOptions.setPageLoadStrategy(PageLoadStrategy.EAGER);
                    firefoxOptions.addArguments("--disable-notifications");
                    driver=new FirefoxDriver(firefoxOptions);
                    break;
                default:
                    System.out.println("No matching browser");
                    driver=null;
            }
        }
//        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));;

        //driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));

        return driver;

    }

    public static WebDriver getDriver() {
        return driver;
        //return tLDriver.get();
    }

    public static Properties getProperties() throws IOException
    {
        FileReader file=new FileReader(System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties");
        p=new Properties();
        p.load(file);
        return p;
    }

    public static Logger getLogger()
    {
        logger=LogManager.getLogger(); //Log4j
        return logger;
    }


}
