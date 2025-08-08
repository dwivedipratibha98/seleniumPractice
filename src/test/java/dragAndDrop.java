import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;


public class dragAndDrop {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = WebDriverManager.chromedriver().create();
        driver.get("https://jqueryui.com/droppable/");
        driver.switchTo().frame(driver.findElement(By.cssSelector(".demo-frame")));
        Thread.sleep(3000);
        Actions action = new Actions(driver);
        WebElement source = driver.findElement(By.cssSelector("div#draggable"));
        WebElement destination = driver.findElement(By.cssSelector("div#droppable"));
        System.out.println( destination.getText());
        action.clickAndHold(source).moveToElement(destination).release().build().perform();
        Thread.sleep(3000);
        System.out.println( destination.getText());
//        actions.dragAndDrop(source,destination);
    }
}
