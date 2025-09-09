package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Myaccount extends BasePage {

	public Myaccount(WebDriver driver) {
		super(driver);
		}
	

		@FindBy(xpath="//input[@id='input-email']") WebElement eMailAddress;
		@FindBy(xpath="//input[@id='input-password']") WebElement password;
		@FindBy(xpath="//*[@type=\"submit\"]") WebElement login;
		@FindBy(xpath="//h2[normalize-space()='My Account']") WebElement myAccount;
		@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Logout']") WebElement logout;;
		@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']") WebElement warning;
		
		public String emailaddress(String emailid) {
			eMailAddress.sendKeys(emailid);
			return emailid;
		}
		
		public String pass(String passwords) {
			password.sendKeys(passwords);
			return passwords;
		}
		
		public void login_btn() {
			login.click();
			
		}
		
		public boolean ismyacountpage() {
			try { 
			return (myAccount.isDisplayed());
			}catch(Exception e) {
				return false;
			}
			}
		
		public void logout() {
			logout.click();
		}
		
		public String warnings() {
			return warning.getText();
		}
		
		
		}