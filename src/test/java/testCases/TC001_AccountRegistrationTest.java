package testCases;

import org.testng.*;
import org.testng.annotations.*;

import pageObjects.*;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {

	@Test(groups={"Regression","Master"})
	public void verify_account_registration() {
		logger.info("***** Starting TC001_AccountRegistrationTest  ****");
		logger.debug("This is a debug log message");

		try {
			HomePage hp = new HomePage(driver);
			hp.clickMyAccount();
			logger.info("Clicked on MyAccount Link.. ");

			hp.clickRegister();
			logger.info("Clicked on Register Link.. ");

			AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
			logger.info("Providing customer details...");
			regpage.setFirstName(randomeString().toUpperCase());
			regpage.setLastName(randomeString().toUpperCase());
			regpage.setEmail(randomeString() + "@gmail.com");

			// string password=randomAlphaNumeric();

			regpage.setPassword(randomeAlphaNumberic());
			regpage.setPrivacyPolicy();
			regpage.clickContinue();

			logger.info("Validating expected message..");
			String confmsg = regpage.getConfirmationMsg();
			Assert.assertEquals(confmsg, "Your Account Has Been Created!");
			logger.info("Test passed");
		} catch (Exception e) {
			// TODO: handle exception
			logger.error("Test failed: " + e.getMessage());
			logger.error("Debug Log...");			
			Assert.fail("Test failed: " + e.getMessage());
		} finally {
			logger.info("***** Finished TC001_AccountRegistrationTest *****");
		}
	}
}
