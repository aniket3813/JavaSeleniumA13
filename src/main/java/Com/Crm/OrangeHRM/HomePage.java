package Com.Crm.OrangeHRM;


	
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

		public class HomePage {
			 @FindBy(xpath = "//span[text()='Admin']")
			 private WebElement admin;
			 
			 @FindBy(className = "oxd-topbar-header-userarea")
			 private WebElement profile_icon;
			 
			 @FindBy(xpath = "//a[text()='Logout']")
			 private WebElement logout;
			 
			 public HomePage(WebDriver cd)
			 {
				 PageFactory.initElements(cd,this);
			 }
			 
			 public WebElement admin()
			 {
				 return admin;
			 }
			 
			 public WebElement profile_icon()
			 {
				 return profile_icon;
			 }
			 public WebElement logout()
			 {
				 return logout;
			 }

	}


