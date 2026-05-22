package stepDefinitions;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.UpcomingBikes;
import PageObjects.UsedCars;
import factory.baseclass;
import hooks.hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class GettingUsedCars {

    WebDriver driver;
    JavascriptExecutor js;
    WebDriverWait wait;
    HomePage homePage;
    UsedCars usedCars;
    UpcomingBikes upcomingBikes;
    LoginPage loginPage;

    @Given("the user is on ZigWheels homepage")
    public void the_user_is_on_zig_wheels_homepage() {
        driver= hooks.driver;
        homePage = new HomePage(driver);
        usedCars = new UsedCars(driver);

        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
    }

    @When("the user clicks on More option")
    public void the_user_clicks_on_more_option() {
        homePage.clickmore();

        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
    }

    @When("the user clicks on Used Cars")
    public void the_user_clicks_on_used_cars() {
        homePage.usedcars();


        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
    }

    @When("the user selects Chennai")
    public void the_user_selects_chennai() {

        usedCars.chennai();

        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
    }

    @Then("all the popular models should be displayed")
    public void all_the_popular_models_should_be_displayed() {
        usedCars.models();
    }

    @Given("user launches zigwheels application")
    public void user_launches_zigwheels_application() {
        //driver = hooks.driver;
        driver= baseclass.getDriver();
        homePage = new HomePage(driver);
        upcomingBikes = new UpcomingBikes(driver);

    }


    // Write code here that turns the phrase above into concrete actions
    //throw new io.cucumber.java.PendingException();

    @When("user clicks on New Bikes")
    public void user_clicks_on_new_bikes() {
        homePage.clicknewbikes();
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
    }

    @When("user selects Upcoming Bikes")
    public void user_selects_upcoming_bikes() {
        homePage.upcoming();


        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
    }

    @When("user selects Honda brand")
    public void user_selects_honda_brand() {
        upcomingBikes.Honda();

        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
    }

    @Then("user prints bikes under {int} lakh with name price and launch date")
    public void user_prints_bikes_under_lakh_with_name_price_and_launch_date(Integer int1) {
        upcomingBikes.printbiksunder4lakh();


        }
        //driver.quit();

    @Given("user launches zigweels application")
    public void user_launches_zigweels_application() {
        // Write code here that turns the phrase above into concrete actions
        driver = hooks.driver;
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
    }
    @When("user is navigated to login page")
    public void user_is_navigated_to_login_page() {
        homePage.clickProfile();
    }
    @When("user selects google")
    public void user_selects_google() {
        loginPage.selectGoogle();
    }
    @When("user enters invalid mail")
    public void user_enters_invalid_mail() {
        loginPage.sendInvalidMail();
    }
    @Then("error message should be printed")
    public void error_message_should_be_printed() {
        loginPage.getErrorMsg();
        loginPage.takeScreenshot();
    }

}




                            // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();

