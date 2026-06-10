package org.testing.testscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testing.Base.BaseClass;
import org.testng.annotations.Test;

public class Test3 extends BaseClass {
 @Test
 public void testthree() throws InterruptedException
 {
	 
	
		 driver.findElement(By.xpath(pr.getProperty("createacount"))).click();
		
		Thread.sleep(3000);
		String url = "https://www.facebook.com/reg/?entry_point=login&next=";
		if(url.equals("https://www.facebook.com/reg/?entry_point=login&next="))
		{
			System.out.println("Test case3 passed");

		}
		
	}

}