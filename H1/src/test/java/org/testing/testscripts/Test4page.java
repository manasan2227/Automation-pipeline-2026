package org.testing.testscripts;

import org.testing.Base.BaseClass;
import org.testing.pages.LoginPage;
import org.testng.annotations.Test;

public class Test4page extends BaseClass {
	@Test
	public void sign()
	{
		LoginPage lp=new LoginPage(driver , pr);
		lp.clickLogin("abc@gmail.com", "12345");
		
	}
	
	

}
