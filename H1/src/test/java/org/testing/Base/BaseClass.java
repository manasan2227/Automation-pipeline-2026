package org.testing.Base;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {

    public ChromeDriver driver;
    public Properties pr;

    @BeforeMethod
    public void openbro() throws IOException {

        File f = new File("./object.properties");
        FileReader fr = new FileReader(f);

        pr = new Properties();
        pr.load(fr);

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
    }

    @AfterMethod
    public void closebro() {

        
            driver.quit();
        
    }
}