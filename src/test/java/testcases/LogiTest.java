package testcases;

import java.io.IOException;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.TestBase;
import pages.LoginPage;

public class LogiTest extends TestBase {
	
	LoginPage obj;
	@BeforeClass
	public void classinit() throws IOException
	{
		obj=new LoginPage(driver);
	}
	
	@Test
	public void tc001()
	{
		obj.setUser("Gopu");
		
	}

}
