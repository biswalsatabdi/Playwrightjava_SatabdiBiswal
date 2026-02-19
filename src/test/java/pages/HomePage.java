package pages;

import com.microsoft.playwright.Page;

public class HomePage {
	private Page page;
	private final String accessButton="//div[contains(@class,'next_card_border')][.//div[normalize-space()='QA Testing 2']]//a[normalize-space()='Access']";
	
	
	public HomePage (Page page) {
		this.page=page;
	}
	
	public void clickAccessButton() {
		page.click(accessButton);
		
	}

}
