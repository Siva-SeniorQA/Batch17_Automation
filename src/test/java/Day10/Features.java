package Day10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.time.Duration;

public class Features {
    public static void main(String[] args) {
        EdgeOptions edgeOptions=new EdgeOptions();
        //edgeOptions.addArguments("--headless=new");
        //edgeOptions.setAcceptInsecureCerts(true);
        //edgeOptions.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
        edgeOptions.addArguments("--incognito");
        WebDriver driver=new EdgeDriver(edgeOptions);
        //driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.get("https://expired.badssl.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")).sendKeys("Admin");
//
//        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input")).sendKeys("admin123");
//
//        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
//
//        System.out.println("Successfully logined");


    }
}
