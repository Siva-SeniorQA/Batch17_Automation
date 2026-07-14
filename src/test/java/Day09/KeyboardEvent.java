package Day09;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class KeyboardEvent {

    public static void main(String[] args) {

        WebDriver driver=new EdgeDriver();
        driver.get("https://text-compare.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//*[@id=\"inputText1\"]")).sendKeys("In Selenium, Mouse Hover is performed using the Actions class. It simulates moving the mouse pointer over a web element, which is commonly used to reveal hidden menus, tooltips, or dropdowns.");

        Actions actions=new Actions(driver);
        //Ctl+A
        actions.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();


        //Ctr+C
        actions.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
        //TAB
        actions.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
        //Ctr+V
        actions.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();

        //CTR+ALT+SHIFT+A

        actions.keyDown(Keys.CONTROL).keyDown(Keys.ALT).keyDown(Keys.SHIFT).sendKeys("A").keyUp(Keys.SHIFT).keyUp(Keys.ALT).keyUp(Keys.CONTROL).perform();


    }
}
