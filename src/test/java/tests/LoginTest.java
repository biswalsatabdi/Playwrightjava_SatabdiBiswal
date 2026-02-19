package tests;

import org.testng.annotations.Test;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import base.BaseTest;

public class LoginTest extends BaseTest {
	@Test
	public void test() {
	    page.navigate("https://app.thinktalentnext.com/oauth-service/oauth/authorize?response_type=code&client_id=next&scope=email&redirect_uri=https://app.thinktalentnext.com/landing-user/login/user-authorized&USER_TYPE=USER");
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("E-mail")).click();
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("E-mail")).fill("satabdi.biswal@thinktalentindia.com");
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).click();
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("13972684");
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Log in")).click();
	    Page page1 = page.waitForPopup(() -> {
	      page.locator("div:nth-child(11) > .next_card_border > .card-body > .text-end > .next_btn").click();
	    });
	    
//	    page1.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("CSI csi for playwright")).click();
//	    page1.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Next")).click();
//	    page1.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
//	    page1.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
//	    page1.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Previous")).click();
//	    page1.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
//	    page1.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("profile")).click();
//	    page1.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(" Logout")).click();
//	    page1.navigate("https://qatest21.thinktalentnext.com/self-registration/registration/user-registration");
	  }
}
