package pages;

import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.Locatorutiliy;

public class LoginPage extends Locatorutiliy {
	WebDriver driver;
	
	
//	@FindBy(id=pro.getProperty("usernambox"));
//	WebElement usernambx;
	

	public LoginPage(WebDriver driver) throws IOException {
		
		super();
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	

	
	
	public void setUser(String user)
	{	WebElement usernambx=driver.findElement(By.id(pro.getProperty("usernambox")));
		usernambx.sendKeys(user);
	}
	
	

}



