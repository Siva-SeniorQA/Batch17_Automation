package Day03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Login {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver=new EdgeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        //driver.get("https://testautomationpractice.blogspot.com/#");
//        driver.get("boolean result=driver.findElement(By.xpath(\"//*[@id=\\\"male\\\"]\")).isSelected();//false\n" +
//                "        System.out.println(result);")
        String title=driver.getTitle();
        System.out.println(title);
        Thread.sleep(5000);
        String url=driver.getCurrentUrl();
        System.out.println(url);
//        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")).sendKeys("Admin");
//        Thread.sleep(5000);
//        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input")).sendKeys("admin123");
//        Thread.sleep(5000);
//        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
//        String url1=driver.getCurrentUrl();
//        System.out.println(url1);
//        String title1=driver.getTitle();
//        System.out.println(title1);
//        String pagesource=driver.getPageSource();
//        System.out.println(pagesource);

//        boolean result=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[1]/img")).isDisplayed();//true
//        System.out.println(result);
//       boolean result1= driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).isEnabled();//true
//        System.out.println(result1);

//        boolean result=driver.findElement(By.xpath("//*[@id=\"male\"]")).isSelected();//false
//        System.out.println(result);
//        driver.findElement(By.xpath("//*[@id=\"male\"]")).click();
//        Thread.sleep(5000);
//        boolean result1=driver.findElement(By.xpath("//*[@id=\"male\"]")).isSelected();//false
//        System.out.println(result1);
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[3]/div[2]/p[2]/a")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[3]/div[2]/p[2]/a")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[3]/div[2]/p[2]/a")).click();
        Thread.sleep(5000);
        driver.close();
        Thread.sleep(5000);
        driver.quit();

    }
}
