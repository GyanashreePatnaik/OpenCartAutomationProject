package Opencart.register;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.comparison.ImageDiff;
import ru.yandex.qatools.ashot.comparison.ImageDiffer;

public class TC_RF_009 extends BaseTest{

    @Test
    public void verifyingRegisteringAnAccountByProvidingInvalidEmailAddress() throws IOException, InterruptedException {
        
        // Setup Chrome driver
       
        
        // Fill registration form with invalid email
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Register']")).click();
        driver.findElement(By.name("firstname")).sendKeys("Gyanashree");
        driver.findElement(By.name("lastname")).sendKeys("Patanaik");
        driver.findElement(By.id("input-email")).sendKeys("gyanashree.patnaik@");
        driver.findElement(By.name("telephone")).click();
        driver.findElement(By.name("telephone")).sendKeys("9876545672");
        driver.findElement(By.name("password")).sendKeys("gyana@12345");
        driver.findElement(By.name("confirm")).sendKeys("gyana@12345");
        driver.findElement(By.xpath("//input[@name='agree']")).click();
        driver.findElement(By.xpath("//input[@value='Continue']")).click();

        Thread.sleep(3000); // wait for page to update

        // Capture normal screenshot of the form
        File scrScreenshot1 = driver.findElement(By.xpath("//form[@class='form-horizontal']"))
                                .getScreenshotAs(OutputType.FILE);
        FileHandler.copy(scrScreenshot1, new File(System.getProperty("user.dir") + "\\Screenshot\\actualsc1.png"));
        BufferedImage actualBFImg = ImageIO.read(new File(System.getProperty("user.dir") + "\\Screenshot\\actualsc1.png"));

        // Capture screenshot ignoring the blinking cursor in the email field
        Screenshot actualScreenshotIgnoreCursor = new AShot()
                .addIgnoredElement(By.id("input-email")) // ignore blinking cursor
                .takeScreenshot(driver); // pass WebDriver, not WebElement
        BufferedImage actualBFImgIgnoreCursor = actualScreenshotIgnoreCursor.getImage();

        // Load expected screenshot
        BufferedImage expectedBFImg = ImageIO.read(new File(System.getProperty("user.dir") + "\\Screenshot\\expectedsc1.png"));

        // Compare both screenshots
        ImageDiff diffNormal = new ImageDiffer().makeDiff(expectedBFImg, actualBFImg);
        ImageDiff diffIgnoreCursor = new ImageDiffer().makeDiff(expectedBFImg, actualBFImgIgnoreCursor);

        // Pass if either matches
        boolean match = !diffNormal.hasDiff() || !diffIgnoreCursor.hasDiff();
        System.out.println("Match (with or without cursor): " + match);
        Assert.assertTrue(match, "Screenshot did not match either version (with cursor or without cursor)");

        driver.quit();
    }
}
