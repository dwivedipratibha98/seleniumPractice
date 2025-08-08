import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Iterator;
import java.util.Set;

public class windowHandlePractice {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = WebDriverManager.chromedriver().create();
        driver.get("https://rahulshettyacademy.com/loginpagePractise/");
        driver.findElement(By.xpath("//a[@class='blinkingText']")).click();
        Thread.sleep(2000);
        Set<String> windowHandles = driver.getWindowHandles();
        Iterator<String> windows = windowHandles.iterator();
        String parentId = windows.next();
        String childId = windows.next();
        driver.switchTo().window(childId);
        System.out.println(driver.findElement(By.cssSelector("p a")).getText());
        driver.switchTo().window(parentId);
        System.out.println(driver.getCurrentUrl());
//       for(String w : windowHandles){
//           if(!(w.equals(driver.getWindowHandle()))){
//               System.out.println(driver.getTitle());
//           }
//       }
    }
}
