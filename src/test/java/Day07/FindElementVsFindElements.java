package Day07;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class FindElementVsFindElements {

    public static void main(String[] args) {

        WebDriver driver=new EdgeDriver();
        driver.get("https://automationexercise.com/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();


//        driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/form/input[2]")).sendKeys("aaa@yopmail.com");
//        driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/form/input[3]")).sendKeys("admin123");
//        driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/form/button")).click();

        driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[2]")).sendKeys("AAA");
        driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[3]")).sendKeys("AAA@yopmail.com");
        driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/button")).click();

//        WebElement day=driver.findElement(By.xpath("//*[@id=\"days\"]"));
//        WebElement month=driver.findElement(By.xpath("//*[@id=\"months\"]"));
//        WebElement year=driver.findElement(By.xpath("//*[@id=\"years\"]"));
//
//        Select select1=new Select(day);
//        Select select2=new Select(month);
//        Select select3=new Select(year);
//
//        select1.selectByValue("23");
//        select2.selectByIndex(3);
//        select3.selectByVisibleText("2021");
//
//        WebElement country2=driver.findElement(By.xpath("//*[@id=\"country\"]"));
//        Select s=new Select(country2);
//        s.selectByVisibleText("Australia");

       //List<WebElement> country= driver.findElements(By.xpath("//*[@id=\"country\"]"));


       //WebElement country1=driver.findElement(By.xpath("//*[@id=\"country\"]"));

//       for(WebElement countryname:country)
//       {
//           String coutrylist=countryname.getText();
//           System.out.println(coutrylist);
//
//       }

        WebElement coutylist=driver.findElement(By.xpath("//*[@id=\"country\"]"));

            Select select=new Select(coutylist);
            List<WebElement> allcoutry=select.getOptions();

            for(WebElement countryname:allcoutry)
            {
               String countrynamelist= countryname.getText();
                System.out.println(countrynamelist);
                String expected_country="Israel";

                if(expected_country.equals(countrynamelist))
                {
                    countryname.click();
                }
            }




    }
}
