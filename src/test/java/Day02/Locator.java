package Day02;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Locator {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver=new EdgeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");

        driver.findElement(By.xpath("//button[starts-with(text(),\"ST\")]")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//button[starts-with(text(),\"ST\")]")).click();

    }
}
