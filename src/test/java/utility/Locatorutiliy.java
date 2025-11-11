package utility;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class Locatorutiliy {
	
	protected Properties pro;
	public Locatorutiliy() throws IOException
	{
		FileReader fle=new FileReader("D:\\AutomationTestingCodes\\Day06_mavenstart\\src\\test\\resources\\locator.properties");
		pro=new Properties();
		pro.load(fle);
	}

}
