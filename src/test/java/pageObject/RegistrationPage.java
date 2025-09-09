package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {

	public RegistrationPage(WebDriver driver) {
		super(driver);
		}
	
	
	@FindBy(xpath="//input[@id='input-firstname']")WebElement firstName;
	@FindBy(xpath="//input[@id='input-lastname']") WebElement lastName;
	@FindBy(xpath="//input[@id='input-email']") WebElement eMail;
	@FindBy(xpath="//input[@id='input-telephone']") WebElement telephone;
	@FindBy(xpath="//input[@id='input-password']") WebElement password;
	@FindBy(xpath="//input[@id='input-confirm']")WebElement passwordConfirm;
	@FindBy(xpath="//input[@name='agree']") WebElement agree;
	@FindBy(xpath="//input[@value='Continue']") WebElement Continue;
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']") WebElement yourAccountHasBeenCreated;
	
	public String firstname_txt(String firstname) {
		firstName.sendKeys(firstname);
		return firstname;
	}
	
	public String lastName_txt(String tlastName) {
		lastName.sendKeys(tlastName);
		return tlastName;
	}
	
	public String email_txt(String email) {
		eMail.sendKeys(email);
		return email;
	}
	
	public String Tele_txt(String tele) {
		telephone.sendKeys(tele);
		return tele;
	}
	
	public String pass_txt(String pass) {
		password.sendKeys(pass);
		return pass;
	}
	
	public String pass_confir(String pass_confirm) {
		passwordConfirm.sendKeys(pass_confirm);
		return pass_confirm;
	}
	
	public void agre_btn() {
		agree.click();
	}
	
	public void count_btn() {
		Continue.click();
	}
	
	public String Reg_crtd() {
		try {
		return (yourAccountHasBeenCreated.getText());
	}
	catch(Exception e) {
		return (e.getMessage());
	}
	}
}