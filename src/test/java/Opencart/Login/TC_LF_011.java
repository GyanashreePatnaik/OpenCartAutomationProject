package Opencart.Login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC_LF_011 {

    @Test
    public void ValidateLogingIntoTheApplicationUsingInactiveCredentials() throws InterruptedException{

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://opencart.abstracta.us/");
        
        driver.findElement(By.xpath("//button[contains(text(), 'Advance')]")).click();
		driver.findElement(By.xpath("//a[@id='proceed-link']")).click();

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Login")).click();

        driver.findElement(By.id("input-email")).sendKeys("nisha11@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("xyzabc234");
        driver.findElement(By.xpath("//input[@value='Login']")).click();

        String actualWarningMessage =
                driver.findElement(By.cssSelector("div.alert-danger")).getText();

        Assert.assertTrue(
                actualWarningMessage.contains(
                        "Warning: No match for E-Mail Address and/or Password."
                )
        );

        driver.quit();
    }
}
