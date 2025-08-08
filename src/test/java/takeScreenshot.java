import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class takeScreenshot {
    static WebDriver driver;

    public static void main(String[] args) throws IOException {
      driver = WebDriverManager.chromedriver().create();
        driver.get("https://google.com");
        takeScreenshots("Google_Homepage");
    }

    //cresting a utility method

    public static void takeScreenshots(String filename) throws IOException {
       File file = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(file, new File("C://Users//Pratibha Dwivedi//IdeaProjects//seleniumPractice//src//test//java/"+ filename+".png"));
    }
}
