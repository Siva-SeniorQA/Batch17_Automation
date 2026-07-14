package Day01;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BrowserLaunch {

    public static void main(String[] args) {


        WebDriver driver=new EdgeDriver();//upcasting
        driver.get("https://www.selenium.dev/downloads/");
        WebDriver driver1=new ChromeDriver();
        WebDriver driver2=new SafariDriver();
        WebDriver driver3=new InternetExplorerDriver();
        WebDriver driver4=new FirefoxDriver();


    }
}
