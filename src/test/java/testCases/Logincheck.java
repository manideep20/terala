package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.Myaccount;
import testBase.Baseclass;
import utilities.DataProviders;

public class Logincheck extends Baseclass {

    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class)
    public void login(String email, String pass, String exp) {

        try {
            logger.info("----- Starting login test with email: " + email + " -------");

            // Navigate to Login
            HomePage hp = new HomePage(driver);
            hp.clickMyaccount();
            hp.login();

            // Perform Login
            Myaccount ma = new Myaccount(driver);
            ma.emailaddress(email);
            ma.pass(pass);
            ma.login_btn();

            // Check login result
            boolean accountpagelogin = false;
            String warningMsg = "";

            try {
                accountpagelogin = ma.ismyacountpage();  // check if login successful
            } catch (Exception e) {
                accountpagelogin = false;
            }

            try {
                warningMsg = ma.warnings();  // capture warning if shown
            } catch (Exception e) {
                warningMsg = "";
            }

            // Validation logic
            if (exp.equalsIgnoreCase("valid")) {
                if (accountpagelogin) {
                    hp.clickMyaccount();
                    ma.logout();
                    logger.info("✅ Login successful for valid credentials: " + email);
                    Assert.assertTrue(true,warningMsg);
                } else {
                    logger.error("❌ Login failed for valid credentials: " + email);
                    Assert.assertTrue(false,warningMsg);
                }
            } 
            else if (exp.equalsIgnoreCase("invalid")) {
                if (!warningMsg.isEmpty() && warningMsg.contains("Warning")) {
                    logger.info("✅ Login failed as expected for invalid credentials: " + email);
                    Assert.assertTrue(false,warningMsg);
                } else {
                    logger.error("❌ Login succeeded for invalid credentials: " + email);
                    Assert.assertTrue(true,warningMsg);
                }
            }

            logger.info("----- Completed login test -------");

        } catch (Exception e) {
            logger.error("Exception occurred in login test: " + e.getMessage());
            Assert.fail("Test execution failed due to exception.");
        }
    }
}
