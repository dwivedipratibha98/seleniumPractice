package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPageStep {

    WebDriver driver;

    @Given("User is on landing page")
    public void user_is_on_landing_page() {
        // Write code here that turns the phrase above into concrete actions
        driver = WebDriverManager.chromedriver().create();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");

    }
    @When("User search with shortName {string}")
    public void user_search_with_short_name_and_extract_the_search_result(String shortName) {
        // Write code here that turns the phrase above into concrete actions
        driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortName);
    }

}
