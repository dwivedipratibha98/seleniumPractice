import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class rightClick {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = WebDriverManager.chromedriver().create();
        driver.get("https://selenium08.blogspot.com/2019/12/right-click.html");
        driver.manage().window().maximize();
        Actions action = new Actions(driver);
        WebElement ele = driver.findElement(By.cssSelector("div#div-context"));
        action.contextClick(ele);
        Thread.sleep(5000);
    }
}
