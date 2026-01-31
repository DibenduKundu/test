import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShot {
    public static void main(String[] args) throws IOException {
        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();

        driver.get("https://www.google.com");
        
        //Element based screenshot
        WebElement dr = driver.findElement(By.className("lnXdpd"));
        File srcFile = dr.getScreenshotAs(OutputType.FILE);
        FileHandler.copy(srcFile, new File("I:/NewSelenium/Introduction/src/screenshot/screenshot.png"));
        
        
        // Full page screenshot
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileHandler.copy(src, new File("I:/NewSelenium/Introduction/src/screenshot/screenshot1.png"));
        
        
        driver.quit();
    }
}
