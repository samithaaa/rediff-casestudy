package org.ictkerala.test.testcases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffConfig {
	
WebDriver driver;
	
	public void setUp() {
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}

}
