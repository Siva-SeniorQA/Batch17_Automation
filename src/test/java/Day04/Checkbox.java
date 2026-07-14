package Day04;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;
import java.util.List;

public class Checkbox {
    public static void main(String[] args) {
        WebDriver driver=new EdgeDriver();
        driver.get("https://testautomationpractice.blogspot.com/#");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();

      List<WebElement> checkbox= driver.findElements(By.xpath("//input[@class=\"form-check-input\"][@type=\"checkbox\"]"));
      for(int i=3;i<checkbox.size();i++)
      {
          checkbox.get(i).click();
      }
    }
}
