import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class relationalXpathPractice {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = WebDriverManager.chromedriver().create();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        System.out.println(driver.findElement(By.xpath("//div/button[1]/following-sibling::button[1]")).getText());


        //dropdowns
       WebElement ele =  driver.findElement(By.cssSelector("#dropdown-class-example"));
        Select select = new Select(ele);
        select.selectByVisibleText("Option2");
        Thread.sleep(5000);
        select.selectByValue("option3");
        Thread.sleep(5000);
        select.selectByIndex(1);
        Thread.sleep(5000);




    }
}
