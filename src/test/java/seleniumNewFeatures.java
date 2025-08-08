import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

public class seleniumNewFeatures {

    public static void main(String[] args) throws InterruptedException, IOException {


        //Relative locators
        //.above() , .below() , .toLeftOf(), .toRightOf()

        WebDriver driver = WebDriverManager.chromedriver().create();
        driver.manage().window().maximize();
//        driver.get("https://rahulshettyacademy.com/angularpractice/");
//       WebElement nameEditBox =  driver.findElement(By.cssSelector("input[name='name']"));
//        System.out.println(driver.findElement(with(By.tagName("label")).above(nameEditBox)).getText());

        //switchingNewTabWindow

        driver.get("https://rahulshettyacademy.com/angularpractice/");
        driver.switchTo().newWindow(WindowType.WINDOW);
        Set<String> handles = driver.getWindowHandles();
        Iterator<String> it = handles.iterator();
        String parentWindow = it.next();
        String childWindow = it.next();
        driver.get("https://rahulshettyacademy.com/");
        driver.findElement(By.linkText("Courses")).click();
        Thread.sleep(5000);
        String courseName = driver.findElement(By.xpath("//h2[@class='tracking-tight ProductTitle text-xl font-semibold line-clamp-2']")).getText();
        driver.switchTo().window(parentWindow);
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("input[name='name']")).sendKeys(courseName);
        Thread.sleep(3000);

        //Take screenshot of a particular element
        WebElement name = driver.findElement(By.cssSelector("input[name='name']"));
        File file = name.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(file, new File("logo.png"));
        System.out.println(name.getRect().getDimension().getHeight());
        System.out.println(name.getRect().getDimension().getWidth());



    }
}
