import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class readProperties {

    public static void main(String[] args) throws IOException, InterruptedException {
        WebDriver driver = WebDriverManager.chromedriver().create();
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("C://Users//Pratibha Dwivedi//IdeaProjects//seleniumPractice//src//test//java//config.properties");
        prop.load(fis);
        driver.get(prop.getProperty("url"));
        driver.manage().window().maximize();
        driver.findElement(By.id("username")).sendKeys(prop.getProperty("userName"));
        driver.findElement(By.id("password")).sendKeys(prop.getProperty("password"));
        Thread.sleep(2000);
        driver.findElement(By.id("terms")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("signInBtn")).click();
    }
}
