package mmp.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	WebDriver driver;             //null
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void login(String uname,String pword)
	{
		
		driver.findElement(By.name("username")).sendKeys(uname);

		driver.findElement(By.name("password")).sendKeys(pword);

		driver.findElement(By.xpath("//button[@type='submit']")).click();
		 
		
	}
	public String fetchloginSuccessfulText()
	{
		String actual = driver.findElement(By.xpath("//p/strong")).getText();
		return actual;
	}
	public String handleAlert()
	{
		Alert alrt = driver.switchTo().alert();
		String alertmessage = alrt.getText();
		alrt.dismiss();
		return alertmessage;
	}
	 
	
}
