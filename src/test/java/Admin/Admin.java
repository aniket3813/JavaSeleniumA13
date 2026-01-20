package Admin;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class Admin {

	
	
public void admin1()
{
	WebDriver d1=new ChromeDriver();
	d1.manage().window().maximize();
	d1.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	d1.get("https://opensource-demo.orangehrmlive.com/");
	
	
}
	

}
