package Com.Crm.OrangeHRM;


	
	
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;
	
	public class Login {

		
		@FindBy(name = "username")
		private WebElement username;
		
		@FindBy(css = "input[name='password']")
		private WebElement password;
		
		@FindBy(xpath = "//button[@type='submit']")
		private WebElement log_btn;
		
		
		public Login(WebDriver cd)
		{
			PageFactory.initElements(cd,this);
		}
		
		public WebElement username()
		{
			return username;
		}
		
		public WebElement password()
		{
			return password;
		}
		
		public WebElement LoginButton()
		{
			return log_btn;
		}
		
	}


