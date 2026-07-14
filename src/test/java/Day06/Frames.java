package Day06;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class Frames {

    public static void main(String[] args) {
        WebDriver driver=new EdgeDriver();
        driver.get("https://www.selenium.dev/selenium/web/frameset.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();


       //WebElement third= driver.findElement(By.xpath("/html/frameset/frame[3]"));

       driver.switchTo().frame(2);//Swithto third page from main page
        //driver.switchTo().frame("first");
        driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("Sivakumar");
        driver.switchTo().defaultContent();//back to main Webpage
       WebElement fifth= driver.findElement(By.xpath("//*[@id=\"fifth\"]"));
       driver.switchTo().frame("fifth");
       driver.findElement(By.xpath("/html/body/div[1]/p[1]/a")).click();
    }
}
