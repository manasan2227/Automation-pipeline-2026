package org.testing.pages;

import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testing.Base.BaseClass;

public class LoginPage  extends BaseClass{
		
		

	
		
		public LoginPage (ChromeDriver driver, Properties pr)
		{
			this.driver=driver;
			this.pr=pr;
		}
		    public void clickLogin(String email, String psw)
		    {
		        WebElement lo=driver.findElement(By.xpath(pr.getProperty("login")));
		        lo.click();
		    }

}
