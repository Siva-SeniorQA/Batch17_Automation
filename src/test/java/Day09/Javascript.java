package Day09;

import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class Javascript {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new EdgeDriver();
        driver.get("https://text-compare.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        WebElement textarea=driver.findElement(By.xpath("//*[@id=\"inputText1\"]"));
        JavascriptExecutor js=(JavascriptExecutor) driver;//DownCasting
        //driver.findElement(By.xpath("//*[@id=\"inputText1\"]")).sendKeys("In Selenium, Mouse Hover is performed using the Actions class. It simulates moving the mouse pointer over a web element, which is commonly used to reveal hidden menus, tooltips, or dropdowns.");
        js.executeScript("arguments[0].value='Sivakumar';", textarea);
        Actions actions=new Actions(driver);
        //Ctl+A
        actions.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();


        //Ctr+C
        actions.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
        //TAB
        actions.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
        //Ctr+V
        actions.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();

        //driver.findElement(By.xpath("//*[@id=\"compareButton\"]")).click();

      WebElement comparebtn= driver.findElement(By.xpath("//*[@id=\"compareButton\"]"));


    //Alert alert=driver.switchTo().alert();



        js.executeScript("arguments[0].click()",comparebtn);

        js.executeScript("window.scrollBy(0,2000)"," ");
        Thread.sleep(3000);
        js.executeScript("window.scrollBy(0,-2000)"," ");
        Thread.sleep(3000);
        js.executeScript("arguments[0].scrollIntoView()",comparebtn);
        Thread.sleep(3000);
        js.executeScript("document.body.style.zoom='50%' ");
        Thread.sleep(3000);
        js.executeScript("document.body.style.zoom='250%' ");



    }
}
