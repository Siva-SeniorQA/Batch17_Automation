package Day01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.util.List;

public class Locators {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new EdgeDriver();
//        //driver.get("https://testautomationpractice.blogspot.com/");
//        //driver.findElement(By.id("name")).sendKeys("Sivakumar");
//        driver.get("https://testautomationpractice.blogspot.com/");
//        Thread.sleep(5000);
//        driver.findElement(By.className("wikipedia-search-input")).sendKeys("Computer");
//
//        List<WebElement> allinput=driver.findElements(By.tagName("button"));
//        System.out.println(allinput.size());

        driver.get("https://testautomationpractice.blogspot.com/");
        Thread.sleep(5000);
        driver.findElement(By.partialLinkText("Udemy")).click();
    }
}
