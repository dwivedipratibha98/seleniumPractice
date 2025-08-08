import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day1Training {

    public static void main(String[] args) throws InterruptedException {

//        WebDriverManager.chromedriver().setup();
//        WebDriver driver = new ChromeDriver();

        WebDriver driver = WebDriverManager.chromedriver().create();
         driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
        System.out.println(driver.getTitle());
//        driver.quit();
//        driver.getCurrentUrl();
//        driver.getPageSource();

//        driver.findElement(By.id("input-email")).sendKeys("dwivedipratibha.98@gmail.com");
//        driver.findElement(By.name("password")).sendKeys("Pratibha@123");
//        driver.findElement(By.xpath("//input[@type='submit']")).click();
//        Thread.sleep(2000);
//
//        System.out.println(driver.getTitle());
//
//        Thread.sleep(2000);

        driver.findElement(By.id("input-email")).sendKeys("dwivedi.98@gmail.com");
        driver.findElement(By.name("password")).sendKeys("Pratibha");
        driver.findElement(By.xpath("//input[@type='submit']")).click();
        System.out.println(driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).getText());
        Thread.sleep(2000);

    }
}
