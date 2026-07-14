package Day07;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class datePicker {
    public static void main(String[] args) {
        WebDriver driver=new EdgeDriver();
        //WebDriver driver=new EdgeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        //driver.findElement(By.xpath("//*[@id=\"datepicker\"]")).sendKeys("06/30/2026");
        //driver.findElement(By.xpath("//*[@id=\"txtDate\"]")).sendKeys("14/06/2026");
        driver.findElement(By.xpath("//*[@id=\"start-date\"]")).sendKeys("10-12-2020");
    }
}
