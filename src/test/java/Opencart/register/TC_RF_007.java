package Opencart.register;

import java.util.Date;
import Base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_007 extends BaseTest {
    @Test
    public void ValidatingRegisteringAnAccountByProvidingMismatchedPassword() throws InterruptedException {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Register']")).click();

        driver.findElement(By.name("firstname")).sendKeys("Monalisha");
        driver.findElement(By.name("lastname")).sendKeys("Swain");
        driver.findElement(By.id("input-email")).sendKeys(generateNewEmail());
        driver.findElement(By.name("telephone")).sendKeys("9876545672");
        driver.findElement(By.name("password")).sendKeys("Mona@1234");
        driver.findElement(By.name("confirm")).sendKeys("Mona@12345");

        driver.findElement(By.xpath("//input[@type='radio' and @name='newsletter' and @value='0']")).click();
        driver.findElement(By.xpath("//input[@name='agree']")).click();
        driver.findElement(By.xpath("//input[@value='Continue']")).click();

        String expectedWarning = "Password confirmation does not match password!";
        String actualWarning = driver.findElement(By.xpath("//input[@id='input-confirm']/following-sibling::div")).getText().trim();
        Assert.assertEquals(actualWarning, expectedWarning);

        Thread.sleep(3000);
        driver.quit();
    }

    public String generateNewEmail() {
        return new Date().toString().replaceAll("\\s", "").replaceAll("\\:", "") + "@gmail.com";
    }
}
