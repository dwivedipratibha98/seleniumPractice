import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class handlingWaits {
    public static void main(String[] args) {

        WebDriver driver = WebDriverManager.chromiumdriver().create();
        driver.manage().window().maximize();

        //implicit waits - just wait for certain time before throwing an exception
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        //Explicit waits - Condition based
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("signInBtn")));

        //Fluent wait - condition + polling(retry after given time interval) + ignore particular exception
        Wait<WebDriver> fluentWait = new FluentWait<>(driver).withTimeout(Duration.ofSeconds(20)).pollingEvery(Duration.ofSeconds(10)).ignoring(NoSuchElementException.class);
//        fluentWait.until(driver->driver.findElement(By.id("")));
    }
}
