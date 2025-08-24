package AutomationPlayground.GenericUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Baseclass {
	
public static	WebDriver driver;
	
	public void setup() {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	
	public void tearDown() {
	
			try {
				
				System.out.println("Close the browser");
				
			} finally {
				// TODO: handle finally clause
				
				driver.close();
			}
	
	
		
	}

}
