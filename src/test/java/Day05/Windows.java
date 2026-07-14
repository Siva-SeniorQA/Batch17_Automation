package Day05;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;
import java.util.Set;

public class Windows {
    public static void main(String[] args) {

        WebDriver driver=new EdgeDriver();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[3]/div[2]/p[2]/a")).click();
        System.out.println(driver.getWindowHandle());
        Set<String> allwindow=driver.getWindowHandles();
        System.out.println(allwindow);

        for(String win:allwindow)
        {
           String title= driver.switchTo().window(win).getTitle();
            System.out.println(title);
            String expected="OrangeHRM: All in One HR Software for Businesses | OrangeHRM";
            if(expected.equals(title))
            {
                driver.findElement(By.xpath("//*[@id=\"navbarNav\"]/ul[2]/li[3]/a/button")).click();
            }
        }
    }
}
