import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class framesPractice {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = WebDriverManager.chromedriver().create();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

      WebElement ele =  driver.findElement(By.id("courses-iframe"));
      driver.switchTo().frame(ele);
      driver.findElement(By.linkText("Courses")).click();
      Thread.sleep(3000);
        System.out.println(driver.findElement(By.xpath("//h1")).getText());
        System.out.println(driver.switchTo().defaultContent().getTitle());
    }
}
