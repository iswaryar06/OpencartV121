package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {
	@Test(groups={"Sanity","Regression","Master"})
		public void verify_account_registration() throws Exception
		{
			
			logger.info("***** TC001_AccountRegistrationTest"); //this msg will be displayed in log file
			
			try
			{
			HomePage hp=new HomePage(driver); //homepage is in different package...just creating object class can't enough because in homepage cosnstructor is there..constructor will invoke a driver at runtime..it needs a driver
			hp.clickMyAccount();
			logger.info("Clicked on MyAccount Link");			
			
			hp.clickRegister();
			logger.info("Clicked on Register Link");
			
			
			AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
			
			logger.info("Providing customer details....");
			regpage.setFirstName(randomString().toUpperCase());
			regpage.setLastName(randomString().toUpperCase());
			regpage.setEmail(randomString()+"@gmail.com"); //randomly generated email
			regpage.setTelephone(randomNumber());
			
			//if we call alphanumeric first time it will be different, second time also it will be different so store it one variable then call
			
			String password=randomAlphaNumeric();
			regpage.setPassword(password);
			regpage.setConfirmPassword(password);
			regpage.setPrivacyPolicy();	
			regpage.clickContinue();
			Thread.sleep(5);
			
			logger.info("Validating expected message...");
			String confmsg=regpage.getConfirmationMsg();
			if(confmsg.equals("Your Account Has Been Created!"))
			{
				Assert.assertTrue(true);
			}
			else
			{
				logger.error("Test Failed...");
				logger.debug("Debug logs...");
				Assert.assertTrue(false);
			}
			}
			catch(Exception e)
			{
				Assert.fail();
			}
			
			logger.info("***** TC_0001 AccountRegistrationTest *****");
			
		}	

}
