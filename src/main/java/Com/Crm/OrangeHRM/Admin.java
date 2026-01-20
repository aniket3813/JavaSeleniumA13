package Com.Crm.OrangeHRM;


	
	
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;

	public class Admin {

		@FindBy(xpath = "(//button[@type='button'])[6]")
		private WebElement add;
		
		@FindBy(xpath = "(//div[@class='oxd-select-wrapper'])[1]")
		private WebElement userRole;
		
		@FindBy(xpath = "(//div[@class='oxd-select-wrapper'])[2]")
		private WebElement status;
		
		@FindBy(xpath = "(//input[@type='password'])[1]")
		private WebElement password;
		
		@FindBy(className = "oxd-autocomplete-wrapper")
		private WebElement emp_name;
		
		@FindBy(tagName = "(//input[@autocomplete='off'])[1]")
		private WebElement username;

		@FindBy(xpath = "(//input[@type='password'])[2]")
		private WebElement confirm_pass;
		
	}


