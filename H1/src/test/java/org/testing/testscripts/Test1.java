package org.testing.testscripts;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testing.Base.BaseClass;
import org.testing.utilities.Logscapture;
import org.testing.utilities.Screenshotcapture;
import org.testng.annotations.Test;

public class Test1 extends BaseClass {

    @Test
    public void testcaseone() throws InterruptedException, IOException {

        WebElement email =
                driver.findElement(By.xpath(pr.getProperty("email")));
       
        email.sendKeys("abc@gmail.com");
Thread.sleep(3000);
if(email.isDisplayed())
{
	System.out.println(email.getText());
}

Screenshotcapture.takescreenshot(driver, "D:\\Screenshots\\1.png");
Logscapture.takelogs("Test1", "Logs captured sucess");
        WebElement password =
               driver.findElement(By.xpath(pr.getProperty("psw")));
        password.sendKeys("1234");

        driver.findElement(By.xpath(pr.getProperty("login"))).click();
        Screenshotcapture.takescreenshot(driver, "D:\\Screenshots\\2.png");

        Thread.sleep(1000);

        System.out.println("Test Case 1 Passed");
    }
}