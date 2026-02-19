package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest2 extends BaseTest {
	@Test
	public void loginTest1() {
		LoginPage loginpage = new LoginPage(page);
		HomePage homepage = new HomePage(page);
		test.info("navigating to login page");
		page.navigate(
				"https://app.thinktalentnext.com/oauth-service/oauth/authorize?response_type=code&client_id=next&scope=email&redirect_uri=https://app.thinktalentnext.com/landing-user/login/user-authorized&USER_TYPE=USER");
		test.info("Adding username");
		loginpage.addUsername("satabdi.biswal@thinktalentindia.com");
		test.info("Adding password");
		loginpage.addPassword("13972684");
		test.info("clicking login button");
		loginpage.clickLoginButton();
		test.info("clicking accessbutton successfully");
		homepage.clickAccessButton();

	}
	@Test
	public void loginTest2() {
		test.skip("Test skipped");
		throw new SkipException("Test skipped");
	}
	@Test
	public void loginTest3() {
		LoginPage loginpage = new LoginPage(page);
		HomePage homepage = new HomePage(page);
		test.info("navigating to login page");
		page.navigate(
				"https://app.thinktalentnext.com/oauth-service/oauth/authorize?response_type=code&client_id=next&scope=email&redirect_uri=https://app.thinktalentnext.com/landing-user/login/user-authorized&USER_TYPE=USER");
		test.info("Adding username");
		loginpage.addUsername("satabdi.biswal@thinktalentindia.com");
		test.info("Adding password");
		loginpage.addPassword("13972684");
		test.info("clicking login button");
		loginpage.clickLoginButton();
		test.info("clicking accessbutton successfully");
		homepage.clickAccessButton();

	}
	
	
}
