import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class keyboardActions {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = WebDriverManager.chromedriver().create();
        driver.get("https://google.com");
        Actions action = new Actions(driver);
        driver.findElement(By.xpath("//textarea[@title='Search']")).sendKeys("Bangtan boys");
        action.sendKeys(Keys.ENTER).build().perform();
        Thread.sleep(3000);

    }
}
