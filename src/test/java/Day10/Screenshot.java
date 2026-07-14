package Day10;

import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.File;
import java.time.Duration;

public class Screenshot {

    public static void main(String[] args) {

        WebDriver driver=new EdgeDriver();
        driver.get("https://text-compare.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();

        TakesScreenshot ts=(TakesScreenshot) driver;
//        File source=ts.getScreenshotAs(OutputType.FILE);//capturing screenshot
//        File target=new File("src/Screenshot/full.png");//path to storing the screenshot
//        source.renameTo(target);
        WebElement specific=driver.findElement(By.xpath("//*[@id=\"theme-toggle-moon\"]"));
        File source= specific.getScreenshotAs(OutputType.FILE);
        File target=new File("src/Screenshot/sp1.jpg");//path to storing the screenshot
        source.renameTo(target);


    }
}
