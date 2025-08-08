import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class locatorsPractice {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = WebDriverManager.chromedriver().create();
        driver.get("https://rahulshettyacademy.com/locatorspractice/");
        driver.findElement(By.cssSelector("#inputUsername")).sendKeys("Pratibha");
        driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("Password");
//        driver.findElement(By.cssSelector("button[type='submit']")).click();
        driver.findElement(By.linkText("Forgot your password?")).click();
        Thread.sleep(2000);
        System.out.println(driver.findElement(By.xpath("//form/child::h2")).getText());

        driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Pratibha");
        driver.findElement(By.xpath("//input[@type='text'][2]")).sendKeys("pratibha@gmail.com");
        driver.findElement(By.cssSelector("input[type='text']:nth-child(4)")).sendKeys("6843858385");
        driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
        System.out.println(driver.findElement(By.cssSelector(".infoMsg")).getText());
        driver.findElement(By.cssSelector(".go-to-login-btn")).click();

        driver.findElement(By.cssSelector("#inputUsername")).clear();
        driver.findElement(By.cssSelector("#inputUsername")).sendKeys("rahul");
        driver.findElement(By.cssSelector("input[placeholder='Password']")).clear();
        driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("rahulshettyacademy");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(2000);
        System.out.println(driver.findElement(By.cssSelector("div h1")).getText());
        Assert.assertEquals(driver.findElement(By.cssSelector("div h1")).getText(), "Welcome to Rahul Shetty Academy");



    }
}
