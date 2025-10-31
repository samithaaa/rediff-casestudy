package org.ictkerala.test.testpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class RegisterPage {

	WebDriver driver;
	
	public RegisterPage(WebDriver driver) {
		this.driver=driver;
		
	}

	public void setUsername(String name) {
		WebElement uname=driver.findElement(By.cssSelector("input[name^='name']"));
		uname.clear();
		uname.sendKeys(name);
	}
	
	public void setEmail(String mail) {
		WebElement email=driver.findElement(By.cssSelector("input[placeholder='Enter Rediffmail ID']"));
		email.clear();
		email.sendKeys(mail);
		
	}
	public void setPassword(String pass) {
		WebElement passw=driver.findElement(By.cssSelector("input[placeholder='Enter password']"));
		passw.clear();
		passw.sendKeys(pass);
	}
	
	public void retypePass(String passd) {
		WebElement retype=driver.findElement(By.cssSelector("input[placeholder='Retype password']"));
		retype.clear();
		retype.sendKeys(passd);
	}
	
	public void selectDOB(String day,String mnth,String year) {
		Select newobj=new Select(driver.findElement(By.xpath("//select[starts-with(@name,'DOB_Day')]")));
		newobj.selectByVisibleText(day);
	
		Select month=new Select(driver.findElement(By.xpath("//select[starts-with(@name,'DOB_Month')]")));
		month.selectByVisibleText(mnth);
		
		Select years=new Select(driver.findElement(By.xpath("//select[starts-with(@name,'DOB_Year')]")));
		years.selectByVisibleText(year);
	}
	
	public void clickGender() {
		WebElement male=driver.findElement(By.cssSelector("input[value='m']"));
		WebElement female=driver.findElement(By.cssSelector("input[value='f']"));
		female.click();
	}
	
	public void selectCountry(String ctr)
	{
		Select country =new Select(driver.findElement(By.id("country")));
		country.selectByVisibleText(ctr);
	}
	
	public void selectCity(String cty) {
		Select city =new Select(driver.findElement(By.cssSelector("select[name^='city']")));
		city.selectByVisibleText(cty);
	}
	public void setRecovery(String rec)
	{
		WebElement recmail=driver.findElement(By.cssSelector("input[placeholder='Enter recovery email']"));
		recmail.sendKeys(rec);
	}
	public void setMobile(String num) {
		WebElement mobile=driver.findElement(By.id("mobno"));
		mobile.sendKeys(num);
	}
	
	public void registerClk() {
		WebElement reg=driver.findElement(By.id("Register"));
		reg.click();
	}
	
	
}
