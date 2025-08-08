package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageStep {
        WebDriver driver;
    @Given("I launch the URL")
    public void i_launch_the_url() {
        // Write code here that turns the phrase above into concrete actions
        driver = WebDriverManager.chromedriver().create();
        driver.get("https://rahulshettyacademy.com/loginpagePractise/");
    }
    @When("I enter the userName and password")
    public void i_enter_the_user_name_and_password() {
        // Write code here that turns the phrase above into concrete actions
        driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
        driver.findElement(By.id("password")).sendKeys("learning");
    }
    @When("I click on sign in button")
    public void i_click_on_sign_in_button() {
        // Write code here that turns the phrase above into concrete actions
        driver.findElement(By.id("signInBtn")).click();
    }
    @Then("I should be logged in successfully")
    public String i_should_be_logged_in_successfully() {
        // Write code here that turns the phrase above into concrete actions
        return driver.findElement(By.tagName("p")).getText();
    }

    @Then("Validate the header is displayed")
    public void validateTheHeaderIsDisplayed() {
      String blinkingTexT =  driver.findElement(By.xpath("//a[@class='blinkingText']")).getText();
        System.out.println(blinkingTexT);
    }
}
