package Day10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.awt.*;
import java.time.Duration;

public class upload {

    public static void main(String[] args) throws AWTException {

        WebDriver driver=new EdgeDriver();
        driver.get("https://testautomationpractice.blogspot.com/p/download-files_25.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();

       driver.findElement(By.xpath("//*[@id=\"post-body-7103635191948372757\"]/button[3]")).click();


    }
}
