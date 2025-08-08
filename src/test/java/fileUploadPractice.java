import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class fileUploadPractice {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = WebDriverManager.chromedriver().create();
        driver.get("https://demo.automationtesting.in/FileUpload.html");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@type='file']")).sendKeys("C:/Users/Pratibha Dwivedi/Downloads/download.jpg");
        Thread.sleep(2000);
    }
}
