package Day05;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class AlertExample {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new EdgeDriver();
        //driver.get("https://testautomationpractice.blogspot.com/#");
        driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();

//        driver.findElement(By.xpath("//*[@id=\"alertBtn\"]")).click();
//
//        Alert alert=driver.switchTo().alert();
//       // Thread.sleep(5000);
//        alert.accept();
//
//        driver.findElement(By.xpath("//*[@id=\"confirmBtn\"]")).click();
//       // Thread.sleep(5000);
//        alert.accept();
//
//        driver.findElement(By.xpath("//*[@id=\"confirmBtn\"]")).click();
//       // Thread.sleep(5000);
//        alert.dismiss();
//
//        driver.findElement(By.xpath("//*[@id=\"promptBtn\"]")).click();
//        alert.sendKeys("Sivakumar");
//        Thread.sleep(5000);
//        alert.dismiss();


    }
}
