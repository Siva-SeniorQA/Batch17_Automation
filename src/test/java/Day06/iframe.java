package Day06;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class iframe {
    public static void main(String[] args) {
        WebDriver driver=new EdgeDriver();
        driver.get("https://www.selenium.dev/selenium/web/iframes.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();

        //driver.findElement(By.xpath("//*[@id=\"iframe1\"]"));

        driver.switchTo().frame("iframe1");

        driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("Sivakumar");

    }
}
