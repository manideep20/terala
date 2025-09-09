package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.RegistrationPage;
import testBase.Baseclass;

public class Register_Functionality extends Baseclass{
	
	@Test
	public void Registration() {
		try{
		logger.info("--------Test case is getting started----------");
		
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		hp.registrationlink();
		logger.info("clicked on registration link");
		
		RegistrationPage rp = new RegistrationPage(driver);
		
		logger.info("providing details");
		rp.firstname_txt(randomstring().toLowerCase());
		rp.lastName_txt(randomstring());
		rp.email_txt(randomstring()+"@gmail.com");
		rp.Tele_txt(randomnumber());
		String a= rp.pass_txt(Alphanumberic());
		rp.pass_confir(a);
		rp.agre_btn();
		rp.count_btn();
		String title = rp.Reg_crtd();
		logger.info("Checking title");
		
		if(title.equals("Your Account Has Been Created!")) {
			logger.info("Registration page opened");
			Assert.assertTrue(true);
		}
		else {
			logger.error("Test Registration page not lanunched / failed test");
			logger.debug("Debug logs");
			Assert.assertTrue(false);
		}
		
	}catch(Exception e) {
		Assert.fail();
	}
		
	}
}