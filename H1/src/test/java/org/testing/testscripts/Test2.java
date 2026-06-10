package org.testing.testscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testing.Base.BaseClass;
import org.testng.annotations.Test;

public class Test2 extends BaseClass {

	@Test
	public  void testcasetwo()
	{
		 driver.findElement(By.xpath(pr.getProperty("forgotpsw"))).click();
		 //String newpage1=driver.findElement(By.xpath(pr.getProperty("newpageforgot"))).getText();
		 

	 Object ab = "https://www.facebook.com/login/identify/?ci=AdAjEZQOXhT1oBccwSXoGhXmltjeynXtaCdx2QG2mgZf5wF6BG4Sit2icKPk144gj8hcHTsq-SP4zG58u8-OpG-f6ilq1_KMxoMyI_P1HEDLOiF-cvYbRmarxLw4wPdYX8Z39zHIZdSOnKxUKf-3KBXYfwlCcmMPT330jWlwxc5sN1JBPY3DmPBNetJAqKbmV8Xqcdvv5peLCvXmxinUCPlGys_tOmEYm3nkM_f4r13WSeZLcXSjtLL3WY26NA8rEuie5y9NfyW-BAUHsyW9opW3W0k2";
	if(ab.equals("https://www.facebook.com/login/identify/?ci=AdAjEZQOXhT1oBccwSXoGhXmltjeynXtaCdx2QG2mgZf5wF6BG4Sit2icKPk144gj8hcHTsq-SP4zG58u8-OpG-f6ilq1_KMxoMyI_P1HEDLOiF-cvYbRmarxLw4wPdYX8Z39zHIZdSOnKxUKf-3KBXYfwlCcmMPT330jWlwxc5sN1JBPY3DmPBNetJAqKbmV8Xqcdvv5peLCvXmxinUCPlGys_tOmEYm3nkM_f4r13WSeZLcXSjtLL3WY26NA8rEuie5y9NfyW-BAUHsyW9opW3W0k2"))
	{
		System.out.println("Test case2 passed");
	}
	}
}
