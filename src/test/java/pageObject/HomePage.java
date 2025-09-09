package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
		
	}
	
@FindBy(xpath="//span[@class='caret']")
WebElement Myaccount_link;

@FindBy(xpath="//a[normalize-space()='Register']")
WebElement Registration_link;

@FindBy(xpath="//a[normalize-space()='Login']") WebElement login;

public void clickMyaccount(){
	Myaccount_link.click();
	
}

public void registrationlink() {
	Registration_link.click();
}

public void login() {
	login.click();
	
}

}