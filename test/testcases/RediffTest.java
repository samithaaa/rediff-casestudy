package org.ictkerala.test.testcases;

import org.ictkerala.test.testpages.RegisterPage;

public class RediffTest extends RediffConfig{
	
	RegisterPage obj;
	RediffTest() {
		setUp();
		obj=new RegisterPage(driver);
	}
	
	public void tc001() {
		obj.setUsername("Test");
		obj.setEmail("sam123");
		obj.setPassword("asdf@123");
		obj.retypePass("asdf@123");
		obj.selectDOB("15","JUN","2002");
		obj.clickGender();
		obj.selectCountry("India");
		obj.selectCity("Agra");
		obj.setRecovery("abc@gmail.com");
		obj.setMobile("8754903651");
		obj.registerClk();
		}
	

}
