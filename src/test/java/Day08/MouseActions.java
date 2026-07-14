package Day08;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class MouseActions {
    public static void main(String[] args) {

        WebDriver driver=new EdgeDriver();
        //driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
        //driver.get("https://testautomationpractice.blogspot.com/");
        driver.get("https://the-internet.herokuapp.com/hovers");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();

//        WebElement rightbtn=driver.findElement(By.xpath("/html/body/div/section/div/div/div/p/span"));
//        WebElement copy=driver.findElement(By.xpath("/html/body/ul/li[3]/span"));
//
//        Actions actions=new Actions(driver);
//
//        actions.contextClick(rightbtn).click(copy).perform();
//
//
//        Alert alert=driver.switchTo().alert();
//        alert.accept();

//       WebElement text= driver.findElement(By.xpath("//*[@id=\"HTML10\"]/div[1]/button"));
//       text.click();
//
//       Actions actions=new Actions(driver);
//       actions.doubleClick(text).perform();

//        WebElement source=driver.findElement(By.xpath("//*[@id=\"draggable\"]"));
//        WebElement target=driver.findElement(By.xpath("//*[@id=\"droppable\"]"));
//
//        Actions actions=new Actions(driver);
//        actions.dragAndDrop(source,target).build().perform();


       WebElement img=driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[1]/img"));
     WebElement profile=  driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[1]/div/a"));

       Actions actions=new Actions(driver);
       actions.moveToElement(img).click(profile).perform();


    }
}
